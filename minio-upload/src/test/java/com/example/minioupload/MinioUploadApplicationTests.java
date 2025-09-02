package com.example.minioupload;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MinioUploadApplicationTests {

	@Test
	void contextLoads() {
		String fileName = "aaa";
		String end = fileName.substring(fileName.lastIndexOf(".") + 1);
		System.out.println(end);
	}

}
