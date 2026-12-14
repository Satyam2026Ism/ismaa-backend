package com.ismmumbai.service;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class JwtTokenServiceTest {

    @Test
    void generateAndValidateTokenSucceeds() {
        JwtTokenService svc = new JwtTokenService("test-secret-key-at-least-32-bytes-long", 2);
        String token = svc.generateToken("admin");

        Optional<String> subject = svc.validateAndGetSubject(token);
        assertTrue(subject.isPresent());
        assertEquals("admin", subject.get());
    }

    @Test
    void tamperedTokenIsRejected() {
        JwtTokenService svc = new JwtTokenService("test-secret-key-at-least-32-bytes-long", 2);
        String token = svc.generateToken("admin");
        String tampered = token.substring(0, token.length() - 2) + "xx";

        assertTrue(svc.validateAndGetSubject(tampered).isEmpty());
        assertTrue(svc.validateAndGetSubject(null).isEmpty());
        assertTrue(svc.validateAndGetSubject("invalid").isEmpty());
    }

    @Test
    void expiredTokenIsRejected() {
        JwtTokenService svc = new JwtTokenService("test-secret-key-at-least-32-bytes-long", -1);
        String token = svc.generateToken("admin");

        assertTrue(svc.validateAndGetSubject(token).isEmpty());
    }
}
