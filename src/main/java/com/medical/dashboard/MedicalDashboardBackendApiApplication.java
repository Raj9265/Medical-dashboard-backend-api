package com.medical.dashboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;


@SpringBootApplication
@EntityScan("com.medical.dashboard.entity")
public class MedicalDashboardBackendApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(MedicalDashboardBackendApiApplication.class, args);
	}

}
