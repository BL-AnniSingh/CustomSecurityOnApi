package com.security;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;


@SpringBootApplication
public class CustomizeSpringSecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomizeSpringSecurityApplication.class, args);
	}

}
