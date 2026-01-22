package com.genalpha.learningplatform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.genalpha.learningplatform.dto.ApiResponse;
import com.genalpha.learningplatform.dto.auth.AuthResponse;
import com.genalpha.learningplatform.dto.auth.RegisterRequest;
import com.genalpha.learningplatform.security.dto.LoginRequest;
import com.genalpha.learningplatform.service.AuthService;

@RestController
@RequestMapping("/auth")
@Validated
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@RequestBody @Validated RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.ok(new ApiResponse<>(true, "User registered", response));
    }

    @PostMapping("/login")
public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody @Validated LoginRequest request) {
    AuthResponse response = authService.login(request.getEmail(), request.getPassword());
    return ResponseEntity.ok(new ApiResponse<>(true, "Login successful", response));
    }
}

