package com.livemart.backend.service;

import com.livemart.backend.dto.*;
import com.livemart.backend.model.User;
import com.livemart.backend.model.UserToken;
import com.livemart.backend.repository.UserRepository;
import com.livemart.backend.repository.UserTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service @RequiredArgsConstructor
public class AuthService {

    private final UserRepository users;
    private final UserTokenRepository tokens;
    private final PasswordEncoder encoder;

    private static final int TOKEN_DAYS = 30;

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        users.findByEmailIgnoreCase(req.getEmail()).ifPresent(u -> {
            throw new IllegalArgumentException("email already in use");
        });

        User u = User.builder()
                .name(req.getName())
                .email(req.getEmail())
                .region(req.getRegion())
                .loyaltyPoints(0)
                .role(User.Role.CUSTOMER)
                .passwordHash(encoder.encode(req.getPassword()))
                .build();

        u = users.save(u);
        return issueToken(u);
    }

    @Transactional
    public AuthResponse login(LoginRequest req) {
        User u = users.findByEmailIgnoreCase(req.getEmail())
                .orElseThrow(() -> new NoSuchElementException("user not found"));

        if (u.getPasswordHash() == null || !encoder.matches(req.getPassword(), u.getPasswordHash())) {
            throw new IllegalArgumentException("invalid credentials");
        }
        return issueToken(u);
    }

    private AuthResponse issueToken(User u) {
        String token = UUID.randomUUID().toString();
        tokens.save(UserToken.builder()
                .userId(u.getId())
                .token(token)
                .expiresAt(Instant.now().plus(TOKEN_DAYS, ChronoUnit.DAYS))
                .build());

        return AuthResponse.builder()
                .token(token)
                .user(new UserMeDto(u.getId(), u.getName(), u.getEmail(), u.getRegion(), u.getLoyaltyPoints()))
                .build();
    }
}

