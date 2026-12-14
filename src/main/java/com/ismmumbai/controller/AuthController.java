package com.ismmumbai.controller;

import com.ismmumbai.dto.LoginRequest;
import com.ismmumbai.service.JwtTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtTokenService jwtTokenService;

    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password}")
    private String adminPassword;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        if (request != null
                && adminUsername.equals(request.getUsername())
                && adminPassword.equals(request.getPassword())) {
            String token = jwtTokenService.generateToken(adminUsername);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "token", token,
                    "username", adminUsername
            ));
        }
        return ResponseEntity.status(401).body(Map.of("success", false, "message", "Invalid credentials"));
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> me(@RequestHeader(value = "Authorization", required = false) String header) {
        String token = (header != null && header.startsWith("Bearer "))
                ? header.substring(7).trim()
                : null;
        Optional<String> subject = jwtTokenService.validateAndGetSubject(token);
        if (subject.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("authenticated", false));
        }
        return ResponseEntity.ok(Map.of("authenticated", true, "username", subject.get()));
    }
}
