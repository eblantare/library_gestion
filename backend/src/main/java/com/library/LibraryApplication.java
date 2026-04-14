package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryApplication {
    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
        System.out.println("========================================");
        System.out.println("📚 Bibliothèque Application démarrée !");
        System.out.println("🌐 http://localhost:8080");
        System.out.println("========================================");
    }
}