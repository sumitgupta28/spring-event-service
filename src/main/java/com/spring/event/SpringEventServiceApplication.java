package com.spring.event;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SpringEventServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringEventServiceApplication.class, args);
	}

}
