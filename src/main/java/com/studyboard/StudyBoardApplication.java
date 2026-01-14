package com.studyboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the StudyBoard Spring Boot application.
 */
@SpringBootApplication
public class StudyBoardApplication {

    /**
     * Bootstraps the Spring Boot application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(StudyBoardApplication.class, args);
    }
}
