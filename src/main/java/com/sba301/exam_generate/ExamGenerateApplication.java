package com.sba301.exam_generate;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class ExamGenerateApplication {
	public static void main(String[] args) {
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
		System.out.println("✅ Default JVM timezone set to: " + TimeZone.getDefault().getID());

		SpringApplication.run(ExamGenerateApplication.class, args);
	}

}
