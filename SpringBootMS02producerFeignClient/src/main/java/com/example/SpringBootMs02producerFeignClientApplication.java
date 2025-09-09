package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class SpringBootMs02producerFeignClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootMs02producerFeignClientApplication.class, args);
	}

}
