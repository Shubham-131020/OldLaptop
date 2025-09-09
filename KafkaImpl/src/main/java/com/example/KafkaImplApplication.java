package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class KafkaImplApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaImplApplication.class, args);
	}

}
