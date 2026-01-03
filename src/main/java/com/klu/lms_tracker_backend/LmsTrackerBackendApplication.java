package com.klu.lms_tracker_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling 
public class LmsTrackerBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(LmsTrackerBackendApplication.class, args);
	}

}
