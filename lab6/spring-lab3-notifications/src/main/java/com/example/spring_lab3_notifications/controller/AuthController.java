package com.example.spring_lab3_notifications.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_lab3_notifications.model.dto.RegisterRequest;
import com.example.spring_lab3_notifications.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthService authService;

    @PostMapping("/register")
    public String registerUser(
        @RequestBody @Valid RegisterRequest request
    ) {
        authService.registerUser(request);
        return "User registered successfully";
    }

    @PostMapping("/register/admin")
    public String registerAdmin(
        @RequestBody @Valid RegisterRequest request
    ) {
        authService.registerAdmin(request);
        return "Admin registered successfully";
    }
}
