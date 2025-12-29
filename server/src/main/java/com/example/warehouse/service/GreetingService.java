package com.example.warehouse.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String getGreeting() {
        return "Welcome to the Warehouse Spring Boot starter app!";
    }
}
