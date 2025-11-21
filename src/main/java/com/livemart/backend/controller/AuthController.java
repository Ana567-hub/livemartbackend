package com.livemart.backend.controller;

import com.livemart.backend.dto.AuthRequest;
import com.livemart.backend.dto.AuthResponse;
import com.livemart.backend.model.User;
import com.livemart.backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // -----------------------------
    // REGISTER
    // -----------------------------
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, Object> body) {

        try {
            // required fields
            if (!body.containsKey("name") || !body.containsKey("email") || !body.containsKey("password")) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "name, email, and password are required"));
            }

            String name = String.valueOf(body.get("name"));
            String email = String.valueOf(body.get("email"));
            String password = String.valueOf(body.get("password"));

            // optional: role
            String roleStr = body.containsKey("role") ? String.valueOf(body.get("role")) : "CUSTOMER";

            User.Role role;
            try {
                role = User.Role.valueOf(roleStr.trim().toUpperCase());
            } catch (Exception ex) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Invalid role. Allowed: CUSTOMER, RETAILER, WHOLESALER"));
            }

            // optional region
            String region = body.containsKey("region") ? String.valueOf(body.get("region")) : null;

            // call service
            AuthResponse response = authService.register(name, email, password, role, region);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }

    // -----------------------------
    // LOGIN
    // -----------------------------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        try {
            AuthResponse response = authService.login(request.getEmail(), request.getPassword());
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            return ResponseEntity.status(401).body(Map.of("error", ex.getMessage()));
        }
    }
}
