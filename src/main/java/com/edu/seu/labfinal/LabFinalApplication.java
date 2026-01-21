package com.edu.seu.labfinal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class LabFinalApplication {
    public static void main(String[] args) {
        SpringApplication.run(LabFinalApplication.class, args);
    }
}
