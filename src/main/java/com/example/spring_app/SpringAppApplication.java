package com.example.spring_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringAppApplication {

	public static void main(String[] args) {
		ShainService shainService = SpringApplication.run(SpringAppApplication.class, args).getBean(ShainService.class);
		System.out.println(shainService.getName());
	}

}
