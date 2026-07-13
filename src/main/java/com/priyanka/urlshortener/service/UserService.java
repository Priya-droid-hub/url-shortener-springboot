package com.priyanka.urlshortener.service;

import com.priyanka.urlshortener.dto.AuthResponse;
import com.priyanka.urlshortener.dto.LoginRequest;
import com.priyanka.urlshortener.dto.RegisterRequest;
import com.priyanka.urlshortener.entity.User;
import com.priyanka.urlshortener.repository.UserRepository;
import com.priyanka.urlshortener.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public UserService(UserRepository repository,
                       PasswordEncoder encoder,
                       JwtService jwtService) {
        this.repository = repository;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {

        if(repository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }


        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
                encoder.encode(request.getPassword())
        );


        repository.save(user);


        String token = jwtService.generateToken(user.getEmail());


        return new AuthResponse(
                "Registration successful.",
                token,
                user.getName(),
                user.getEmail()
        );
    }

    public AuthResponse login(LoginRequest request) {

        User user = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new AuthResponse(
                "Login successful",
                token,
                user.getName(),
                user.getEmail()
        );
    }
}