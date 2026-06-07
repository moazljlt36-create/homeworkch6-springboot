package com.example.moaz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.controllers", "com.example.models", "com.example.moaz"})
@EntityScan("com.example.models")
@EnableJpaRepositories("com.example.models")
public class MoazApplication {
    public static void main(String[] args) {
        SpringApplication.run(MoazApplication.class, args);
    }
}