package com.insurepro.auth.controller;

import com.insurepro.auth.dto.LoginRequest;
import com.insurepro.auth.dto.LoginResponse;
import com.insurepro.auth.dto.RegisterRequest;
import com.insurepro.auth.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private static final Logger log =
            LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request,
            HttpServletRequest httpRequest) {

        log.info("Login request received for email={}", request.getEmail());
        LoginResponse response = authService.login(request, httpRequest);
        log.info("Login successful for email={}", request.getEmail());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(
            @Valid @RequestBody RegisterRequest request) {

        log.info("Registration request received for email={}", request.getEmail());
        authService.register(request);
        log.info("Registration successful for email={}", request.getEmail());
        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
    }
}