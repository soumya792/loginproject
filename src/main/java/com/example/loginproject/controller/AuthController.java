package com.example.loginproject.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // Ye templates/login.html ko render karega
    }

    @GetMapping("/")
    public String homePage() {
        return "index"; // Login successful hone ke baad index.html dikhayega
    }
}
