package com.rdkp63.ecom_search_services;

import org.springframework.boot.SpringApplication;

public class TestEcomSearchServicesApplication {

	public static void main(String[] args) {
		SpringApplication.from(EcomSearchServicesApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
