package com.myFullstackIbrahim.employee_managment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EmployeeManagmentApplication {

	public static void main(String[] args) {

        SpringApplication.run(EmployeeManagmentApplication.class, args);
	}

}
