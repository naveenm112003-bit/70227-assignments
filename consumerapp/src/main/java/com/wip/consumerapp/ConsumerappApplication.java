package com.wip.consumerapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ConsumerappApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConsumerappApplication.class, args);
	}

}
