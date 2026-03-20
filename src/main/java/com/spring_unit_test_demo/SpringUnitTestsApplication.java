package com.spring_unit_test_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class SpringUnitTestsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringUnitTestsApplication.class, args);
	}

}
