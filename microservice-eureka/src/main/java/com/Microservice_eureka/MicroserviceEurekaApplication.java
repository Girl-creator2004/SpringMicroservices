package com.Microservice_eureka;

import jdk.jfr.Enabled;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;


@EnableEurekaServer // Habilita este servicio como **Servidor Eureka** (service registry)
@SpringBootApplication // Configura la app Spring Boot (autoconfiguración, component scan, etc.)
public class MicroserviceEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceEurekaApplication.class, args);
	}

}
