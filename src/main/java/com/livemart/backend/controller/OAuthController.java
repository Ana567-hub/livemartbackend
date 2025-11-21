package com.livemart.backend.controller;

import com.livemart.backend.dto.AuthResponse;
import com.livemart.backend.model.User;
import com.livemart.backend.service.GoogleAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class OAuthController {
    private final GoogleAuthService googleAuthService;

    @PostMapping("/oauth/google")
    public ResponseEntity<AuthResponse> googleOauth(@RequestBody GoogleOauthRequest req) {
        if (req == null || req.getIdToken() == null) throw new IllegalArgumentException("idToken required");
        User u = googleAuthService.signInWithGoogle(req.getIdToken());
        return ResponseEntity.ok(new AuthResponse(u.getAuthToken(), u.toDto()));
    }

    // small DTO inside controller file for quick copy-paste
    public static class GoogleOauthRequest {
        private String idToken;
        public String getIdToken() { return idToken; }
        public void setIdToken(String idToken) { this.idToken = idToken; }
    }
}