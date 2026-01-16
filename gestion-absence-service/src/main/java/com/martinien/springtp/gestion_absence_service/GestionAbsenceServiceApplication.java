package com.martinien.springtp.gestion_absence_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class GestionAbsenceServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionAbsenceServiceApplication.class, args);
	}

}
