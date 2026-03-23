package com.peoplestrong.exit.workflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ExitWorkflowApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExitWorkflowApplication.class, args);
	}

}
