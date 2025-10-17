package com.sharecare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // ✅ This enables @Scheduled tasks
public class ShareCareApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShareCareApplication.class, args);
	}
}
