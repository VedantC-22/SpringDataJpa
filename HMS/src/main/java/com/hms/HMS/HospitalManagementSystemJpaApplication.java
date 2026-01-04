package com.hms.HMS;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.hms.HMS.*")
public class HospitalManagementSystemJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalManagementSystemJpaApplication.class, args);
	}

}
