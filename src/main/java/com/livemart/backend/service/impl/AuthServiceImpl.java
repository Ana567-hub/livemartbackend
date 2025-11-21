package com.livemart.backend.service.impl;

import com.livemart.backend.dto.AuthResponse;
import com.livemart.backend.model.User;
import com.livemart.backend.repository.UserRepository;
import com.livemart.backend.service.AuthService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository users;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // -------------------------------------------------------
    // REGISTER
    // -------------------------------------------------------
    @Override
    public AuthResponse register(String name,
                                 String email,
                                 String password,
                                 User.Role role,
                                 String region) {

        if (users.findByEmailIgnoreCase(email).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        String hashed = encoder.encode(password);

        User user = User.builder()
                .name(name)
                .email(email)
                .password(hashed)
                .role(role)
                .region(region)
                .authToken(null) // assigned after save
                .loyaltyPoints(0)
                .verified(false)
                .build();

        user = users.save(user);

        // generate token based on user ID
        String token = generateToken(user.getId());
        user.setAuthToken(token);
        users.save(user);

        return AuthResponse.builder()
                .token(token)
                .user(user.toDto())
                .build();
    }

    // -------------------------------------------------------
    // LOGIN
    // -------------------------------------------------------
    @Override
    public AuthResponse login(String email, String password) {

        Optional<User> uOpt = users.findByEmailIgnoreCase(email);
        if (uOpt.isEmpty()) {
            throw new RuntimeException("Invalid email or password");
        }

        User user = uOpt.get();

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        // refresh token every login
        String token = generateToken(user.getId());
        user.setAuthToken(token);
        users.save(user);

        return AuthResponse.builder()
                .token(token)
                .user(user.toDto())
                .build();
    }

    // -------------------------------------------------------
    // SIMPLE TOKEN GENERATION (JWT-LIKE)
    // TokenAuthFilter will accept this
    // -------------------------------------------------------
    @Override
    public String generateToken(Long userId) {
        // simple UUID + userId embedded — works with your TokenAuthFilter
        return userId + "." + UUID.randomUUID();
    }
}

