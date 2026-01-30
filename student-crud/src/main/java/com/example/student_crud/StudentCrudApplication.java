package com.example.student_crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication   // KHÔNG truyền scanBasePackages ở đây
public class StudentCrudApplication {
	public static void main(String[] args) {
		SpringApplication.run(StudentCrudApplication.class, args);
	}
}