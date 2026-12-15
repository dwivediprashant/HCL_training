package com.example.food;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

// Explicitly scan the application's root package for Spring components.
@ComponentScan(basePackages = "com.example.food")
@SpringBootApplication
public class SmartFoodOrderingApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartFoodOrderingApplication.class, args);
	}

}
