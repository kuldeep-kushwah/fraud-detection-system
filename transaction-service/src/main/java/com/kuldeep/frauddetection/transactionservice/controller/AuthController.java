package com.kuldeep.frauddetection.transactionservice.controller;

import com.kuldeep.frauddetection.transactionservice.dto.LoginRequest;
import com.kuldeep.frauddetection.transactionservice.dto.LoginResponse;
import com.kuldeep.frauddetection.transactionservice.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Temporary hardcoded login, just to prove JWT issuing works end-to-end.
 * Real user accounts (stored in Postgres, hashed passwords) would replace
 * this hardcoded check in a production system.
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        if ("admin".equals(request.getUsername()) && "admin123".equals(request.getPassword())) {
            String token = jwtUtil.generateToken(request.getUsername());
            return ResponseEntity.ok(LoginResponse.builder()
                    .token(token)
                    .tokenType("Bearer")
                    .build());
        }
        return ResponseEntity.status(401).build();
    }
}