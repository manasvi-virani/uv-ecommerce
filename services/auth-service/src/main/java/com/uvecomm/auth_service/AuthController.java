package com.uvecomm.auth_service;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
// @RequiredArgsConstructor

public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest req) {
        // For demo: accept any username/password
        String token = jwtService.generateToken(req.username());
        return Map.of("access_token", token);
    }

    public record LoginRequest(String username, String password) {
    }
}