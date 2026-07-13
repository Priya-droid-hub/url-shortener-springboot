package com.priyanka.urlshortener.controller;

import com.priyanka.urlshortener.dto.AuthResponse;
import com.priyanka.urlshortener.dto.LoginRequest;
import com.priyanka.urlshortener.dto.RegisterRequest;
import com.priyanka.urlshortener.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public AuthResponse register(
            @Valid @RequestBody RegisterRequest request) {

        return service.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @Valid @RequestBody LoginRequest request) {

        return service.login(request);
    }
}