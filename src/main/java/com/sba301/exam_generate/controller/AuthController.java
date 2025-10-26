package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.LoginRequest;
import com.sba301.exam_generate.payloads.request.RegisterRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Authentication", description = "Endpoints for user registration and login")
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @Operation(summary = "Register a new user", description = "Creates a new user account with the provided details.")
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
        authService.register(registerRequest);
        BaseResponse response = new BaseResponse();
        response.setMessage("User registered successfully");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }
    @Operation(summary = "User login", description = "Authenticates a user and returns a JWT token upon successful login.")
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        String token = authService.login(loginRequest);
        BaseResponse response = new BaseResponse();
        response.setMessage("User logged in successfully");
        response.setStatus(200);
        response.setData(token);
        return ResponseEntity.ok(response);
    }
}
