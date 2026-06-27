package com.fpt.tradeservice.controller;

import com.fpt.tradeservice.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Endpoint login: nhan username + password, tra JWT.
 *
 * Day la ban DON GIAN cho dev. Production se:
 * - Kiem tra password trong DB (bam bang BCrypt)
 * - Hoac dung OAuth2 / Azure AD de xac thuc
 * - Hoac dung certificate (mTLS) cho system-to-system
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        // Kiem tra credentials (ban don gian, production dung DB/LDAP/OAuth)
        if ("oms-system".equals(username) && "oms-pass".equals(password)) {
            String token = jwtUtil.generateToken(username, "ORDER_SENDER");
            return ResponseEntity.ok(Map.of("token", token));
        }

        if ("trader1".equals(username) && "trader-pass".equals(password)) {
            String token = jwtUtil.generateToken(username, "TRADER");
            return ResponseEntity.ok(Map.of("token", token));
        }

        return ResponseEntity.status(401).body(Map.of("error", "Sai credentials"));
    }
}