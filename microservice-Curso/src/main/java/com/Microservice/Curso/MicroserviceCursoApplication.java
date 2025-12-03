package com.Microservice.Curso;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;



@SpringBootApplication
@EnableDiscoveryClient
//se escanean paquetes en busca de interaces anotadas con @feignClient
@EnableFeignClients(basePackages = "com.Microservice.Curso.client")
public class MicroserviceCursoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceCursoApplication.class, args);
	}

}
