package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api")
public class Getcho {
    @GetMapping("/gechi")
    public String sayHello() {
        return "hello getchi how was u r spring boot journey";
    }
    
    
}
