package com.ibm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootDockerDemoApplication {

	public static void main(String[] args) {
		System.out.println("hi");
		SpringApplication.run(SpringbootDockerDemoApplication.class, args);
	}

}
