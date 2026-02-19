package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import lombok.extern.slf4j.Slf4j;

/**
 * Main entry point for the Library Management System application.
 * Spring Boot application demonstrating OOP, SOLID principles, and design patterns.
 */
@Slf4j
@SpringBootApplication
@ComponentScan(basePackages = "com.library")
public class LibraryManagementSystemApplication {
    
    public static void main(String[] args) {
        log.info("Starting Library Management System Application...");
        SpringApplication.run(LibraryManagementSystemApplication.class, args);
        log.info("Library Management System Application started successfully!");
    }
}
