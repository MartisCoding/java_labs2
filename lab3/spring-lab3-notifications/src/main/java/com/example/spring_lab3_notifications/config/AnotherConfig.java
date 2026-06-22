package com.example.spring_lab3_notifications.config;

import org.springframework.context.annotation.Bean;

public class AnotherConfig {
    @Bean
    public String something() {
        return "Hello from AnotherConfig";
    }
}
