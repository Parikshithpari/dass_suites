package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class DassSuitesApplication {

	public static void main(String[] args) {
		SpringApplication.run(DassSuitesApplication.class, args);
	}

}
