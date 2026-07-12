package com.himalayanproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
public class HimalayanProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(HimalayanProjectApplication.class, args);
	}

}
