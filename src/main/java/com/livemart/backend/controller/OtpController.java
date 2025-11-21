package com.livemart.backend.controller;

import com.livemart.backend.dto.AuthResponse;
import com.livemart.backend.model.User;
import com.livemart.backend.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class OtpController {

    private final OtpService otpService;

    @PostMapping("/request-otp")
    public ResponseEntity<Map<String, Object>> requestOtp(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        int code = otpService.generateOtp(email);
        return ResponseEntity.ok(Map.of("message", "OTP sent (dev)", "code", code));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, Object> body) {
        String email = (String) body.get("email");
        Object codeObj = body.get("code");
        Integer code;
        if (codeObj instanceof Integer) code = (Integer) codeObj;
        else code = Integer.parseInt(String.valueOf(codeObj));

        User u = otpService.verifyOtp(email, code);
        return ResponseEntity.ok(u.toDto());
    }
}