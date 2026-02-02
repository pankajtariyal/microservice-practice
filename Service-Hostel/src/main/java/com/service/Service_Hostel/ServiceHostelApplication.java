package com.service.Service_Hostel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableEurekaClient
@EnableFeignClients
public class ServiceHostelApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceHostelApplication.class, args);
	}

}
