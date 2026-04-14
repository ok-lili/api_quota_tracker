package com.example.apiQuotaProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.apiQuotaProject")
public class ApiQuotaProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiQuotaProjectApplication.class, args);
	}

}
