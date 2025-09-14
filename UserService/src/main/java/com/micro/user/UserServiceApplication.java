package com.micro.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication // it has @configuration also- > so we can also create an bean in this class
@EnableDiscoveryClient   //make user service as discovery client
@EnableFeignClients
public class UserServiceApplication {
	public static void main(String[] args) {

		SpringApplication.run(UserServiceApplication.class, args);
	}

}
