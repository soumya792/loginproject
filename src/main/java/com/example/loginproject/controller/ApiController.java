package com.example.loginproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    // Simple API - Hello
    @GetMapping("/hello")
    public String hello() {
        return "Hello! Welcome to Login Project API!";
    }

    // User Info API
    @GetMapping("/user")
    public String userInfo() {
        return "User is logged in!";
    }

    // Test API
    @PostMapping("/test")
    public String test(@RequestBody String message) {
        return "You sent: " + message;
    }
}
