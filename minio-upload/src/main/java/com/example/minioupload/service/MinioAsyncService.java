package com.example.minioupload.service;

import io.minio.*;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;


@Slf4j
@Service
public class MinioAsyncService {

    @Value("${minio.minShardSize}")
    private long minShardSize;
    @Resource
    private MinioClient minioClient;

    // 同步，分片上传
    public List<String> upload(MultipartFile[] files, String bucketName) throws Exception {
        List<String> fileUrls = new ArrayList<>();

        for (MultipartFile file : files) {
            if (uploadDirect(fileUrls,file,bucketName))
                continue;
            String fileName = calculateFileName(file);

            // 分片上传
            try (InputStream fileInputStream = file.getInputStream()) {
                byte[] buffer = new byte[(int) minShardSize];
                int bytesRead;
                int partNumber = 1;
                List<String> partNames = new ArrayList<>();
                while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                    byte[] chunkData = (bytesRead == buffer.length) ? buffer : trimBuffer(buffer, bytesRead);
                    String partName = fileName + ".part" + partNumber;
                    // 上传每一个分片
                    uploadPart(chunkData, bucketName, partName);
                    partNames.add(partName);
                    partNumber++;
                }
                mergeFileParts(bucketName, fileName, partNames);
            }
            fileUrls.add(getFileUrl(bucketName, fileName));
        }

        return fileUrls; // 返回所有文件的URL列表
    }

    // 异步
    public List<String> asyncUpload(MultipartFile[] files, String bucketName) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(5);
        List<String> fileUrls = new Vector<>();

        for (MultipartFile file : files) {
            if (uploadDirect(fileUrls,file,bucketName))
                continue;
            String fileName = calculateFileName(file);

            // 分片异步上传
            List<CompletableFuture<String>> uploadFutures = new Vector<>();
            try (InputStream fileInputStream = file.getInputStream()) {
                byte[] buffer = new byte[(int) minShardSize];
                int bytesRead;
                int partNumber = 1;

                while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                    int currentPart = partNumber++;
                    byte[] chunkData = Arrays.copyOf(buffer, bytesRead); // 处理最后一个分片大小不够的情况

                    // 异步上传每个分片
                    CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
                        try {
                            String partName = fileName + ".part" + currentPart;
                            uploadPart(chunkData, bucketName, partName);
                            return partName;
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }, executor);
                    uploadFutures.add(future);
                }

                // 等待所有分片上传完成后，再合并文件
                CompletableFuture<Void> allUploads = CompletableFuture.allOf(uploadFutures.toArray(new CompletableFuture[0]));

                allUploads.thenRun(() -> {
                    try {
                        // 收集所有已完成的分片名称
                        List<String> completedPartNames = uploadFutures.stream()
                                .map(CompletableFuture::join)
                                .collect(Collectors.toList());

                        // 合并分片
                        mergeFileParts(bucketName, fileName, completedPartNames);
                        log.info("File {} merged successfully", fileName);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }).join(); // 阻塞直到合并完成

            } catch (Exception e) {
                log.error("Error occurred during file upload", e);
                throw e;
            }

            // 上传完成后获取文件的 URL
            String url = getFileUrl(bucketName, fileName);
            fileUrls.add(url);
        }

        executor.shutdown(); // 关闭线程池
        return fileUrls; // 返回上传文件的URL
    }

    // 直接上传&秒传
    private boolean uploadDirect(List<String> fileUrls,MultipartFile file, String bucketName) throws Exception {
        String fileName = calculateFileName(file);
        // 校验hash 如果minio存在此文件，直接返回地址
        if (isFileAlreadyUploaded(bucketName, fileName)) {
            String url = getFileUrl(bucketName, fileName);
            fileUrls.add(url);
            log.info("file {} is already uploaded", fileName);
            return true;
        }

        long fileSize = file.getSize();
        // 不需要分片,直接上传文件
        if(fileSize <= minShardSize){
            uploadFile(fileName,file, bucketName);
            fileUrls.add(getFileUrl(bucketName, fileName));
            return true;
        }
        return false;
    }

    // 合并分片
    private void mergeFileParts(String bucketName, String fileName, List<String> partNames) throws Exception {
        // AWS S3 中，有一个限制：ComposeObject 一次最多只能合并 32 个源对象（分片）
        // 但是使用minio的 composeObject 时超过32个分片依然能够正确合并，故暂时不处理
        List<ComposeSource> sources = new ArrayList<>();
        for (String partName : partNames) {
            sources.add(ComposeSource.builder()
                    .bucket(bucketName)
                    .object(partName)
                    .build());
        }

        // 合并所有分片到最终的文件
        minioClient.composeObject(
                ComposeObjectArgs.builder()
                        .bucket(bucketName)
                        .object(fileName)  // 最终合并后的文件名
                        .sources(sources)
                        .build()
        );

        // 合并完成后删除分片文件
        for (String partName : partNames) {
            minioClient.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(partName).build());
        }

        log.info("Successfully merged file {} from parts", fileName);
    }

    // // 修剪缓冲区，确保缓冲区的大小与读取的字节数匹配
    private byte[] trimBuffer(byte[] buffer, int length) {
        byte[] trimmedBuffer = new byte[length];
        System.arraycopy(buffer, 0, trimmedBuffer, 0, length);
        return trimmedBuffer;
    }

    // 上传单个分片到 MinIO
    private void uploadPart(byte[] data, String bucketName, String partName) throws Exception {
        minioClient.putObject(PutObjectArgs.builder()
                .bucket(bucketName)
                .object(partName)
                .stream(dataToStream(data), data.length, -1)
                .build());
    }

    // 字节数组转化成流
    private InputStream dataToStream(byte[] data) {
        return new java.io.ByteArrayInputStream(data);
    }

    // 直接上传文件
    private void uploadFile(String fileName, MultipartFile file, String bucketName) throws Exception {
        minioClient.putObject(PutObjectArgs.builder()
                .bucket(bucketName)
                .object(fileName)
                .stream(file.getInputStream(), file.getSize(), -1)
                .build());
    }

    // 计算出格式为 MD5 hash + 后缀的文件名
    private String calculateFileName(MultipartFile file) throws Exception {
        String originalFilename = file.getOriginalFilename();
        assert originalFilename != null;
        String originalSuffix = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
        String suffix = Objects.equals(originalFilename,originalSuffix) ?  "": "." + originalSuffix;
        String md5Hash;
        try (InputStream inputStream = file.getInputStream()) {
            md5Hash = DigestUtils.md5DigestAsHex(inputStream);
        }
        return md5Hash + suffix;
    }

    // 校验文件是否已存在（使用文件名（文件 hash））
    private boolean isFileAlreadyUploaded(String bucketName, String fileHash) {
        try {
            minioClient.statObject(StatObjectArgs.builder()
                    .bucket(bucketName)
                    .object(fileHash)
                    .build());
            return true; // 文件已存在
        } catch (Exception e) {
            return false; // 文件不存在
        }
    }

    // 拼接文件 url
    private String getFileUrl(String bucketName, String fileName) {
        return "http://localhost:9000" + "/" + bucketName + "/" + fileName;
    }

}
