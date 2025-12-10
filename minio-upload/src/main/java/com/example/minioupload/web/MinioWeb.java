package com.example.minioupload.web;

import com.example.minioupload.service.MinioAsyncService;
import io.minio.BucketExistsArgs;
import io.minio.MinioClient;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/minio")
@Slf4j
@AllArgsConstructor
public class MinioWeb {
    private final MinioClient minioClient;

    private final MinioAsyncService minioAsyncService;

    // 异步分片上传
    @PostMapping("/async-upload")
    public ResponseEntity<List<String>> asyncUpload(@RequestPart("files") MultipartFile[] files,
                                               @RequestPart("bucketName") String bucketName) throws Exception {
        long startTime = System.currentTimeMillis();

        boolean bucketExists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if (!bucketExists) {
            return ResponseEntity.notFound().build();
        }

        List<String> urls = minioAsyncService.asyncUpload(files, bucketName);

        long endTime = System.currentTimeMillis();

        System.out.println("文件上传耗时: " + (endTime - startTime) + " 毫秒");

        return ResponseEntity.ok(urls);
    }

    // 同步分片上传
    @PostMapping("/upload")
    public ResponseEntity<List<String>> upload(@RequestPart("files") MultipartFile[] files,
                                                    @RequestPart("bucketName") String bucketName) throws Exception {
        long startTime = System.currentTimeMillis();

        boolean bucketExists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if (!bucketExists) {
            return ResponseEntity.notFound().build();
        }

        List<String> urls = minioAsyncService.upload(files, bucketName);

        long endTime = System.currentTimeMillis();
        System.out.println("文件上传耗时: " + (endTime - startTime) + " 毫秒");

        return ResponseEntity.ok(urls);
    }


    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("success");
    }
}
