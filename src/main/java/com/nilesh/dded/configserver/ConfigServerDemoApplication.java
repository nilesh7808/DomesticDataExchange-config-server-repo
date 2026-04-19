package com.nilesh.dded.configserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConfigServerDemoApplication {

	public static void main(String[] args) {

		SpringApplication.run(ConfigServerDemoApplication.class, args);
		System.out.println("This is a config Server Application which will work as an intermediate.");

	}

}
