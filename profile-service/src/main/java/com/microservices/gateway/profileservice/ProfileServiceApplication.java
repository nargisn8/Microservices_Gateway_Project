package com.microservices.gateway.profileservice; // Sənin paket adın

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient; // Bu import mütləq olmalıdır
import org.springframework.cloud.openfeign.EnableFeignClients; // Bu import gəlməlidir

@EnableFeignClients
@EnableDiscoveryClient // Eureka-ya qeydiyyat üçün əsas açar
@SpringBootApplication
public class ProfileServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(ProfileServiceApplication.class, args);
	}
}