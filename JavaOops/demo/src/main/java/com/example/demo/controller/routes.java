package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Routes {
    
    @GetMapping("/")
    public String home() {
        return "Hello, this is my first Spring Boot application!";
    }
}