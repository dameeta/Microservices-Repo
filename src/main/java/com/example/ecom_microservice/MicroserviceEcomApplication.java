package com.example.ecom_microservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MicroserviceEcomApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceEcomApplication.class, args);
		System.out.println("Hello from Microservice!");
	}

}
