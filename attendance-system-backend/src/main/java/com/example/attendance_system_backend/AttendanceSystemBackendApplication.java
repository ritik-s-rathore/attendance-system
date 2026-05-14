package com.example.attendance_system_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

//@SpringBootApplication
@SpringBootApplication(
		exclude = {DataSourceAutoConfiguration.class}
)
public class AttendanceSystemBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(AttendanceSystemBackendApplication.class, args);
	}

}
