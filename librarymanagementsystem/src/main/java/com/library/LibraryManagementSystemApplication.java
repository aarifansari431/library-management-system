package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Main entry point for the Library Management System application.
 * Spring Boot application demonstrating OOP, SOLID principles, and design patterns.
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.library")
public class LibraryManagementSystemApplication {
    
    public static void main(String[] args) {
        System.out.println("Starting Library Management System Application...");
        SpringApplication.run(LibraryManagementSystemApplication.class, args);
        System.out.println("Library Management System Application started successfully!");
    }
}
