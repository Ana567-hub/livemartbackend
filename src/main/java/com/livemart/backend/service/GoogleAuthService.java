package com.livemart.backend.service;

import com.livemart.backend.model.User;
import com.livemart.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Simple stub for Google OAuth sign-in.
 * It accepts any idToken, pretends to verify it and returns (creates) a User + token.
 */
@Service
@RequiredArgsConstructor
public class GoogleAuthService {
    private final UserRepository users;

    /**
     * Simulate verifying an idToken and return an auth token.
     * If a user with the extracted email exists -> return that user
     * otherwise create one with role CUSTOMER.
     *
     * In a real app you'd call Google tokeninfo endpoint or verify idToken.
     */
    public User signInWithGoogle(String idToken) {
        // For stub: accept idToken like "email:alice@example.com" OR just return a dummy
        String email;
        if (idToken != null && idToken.contains("email:")) {
            email = idToken.split("email:")[1].trim().toLowerCase();
        } else {
            // fallback dummy email derived from token or fixed
            email = "googleuser+" + Math.abs(idToken == null ? 0 : idToken.hashCode()) + "@example.com";
        }

        User user = users.findByEmailIgnoreCase(email).orElseGet(() ->
                User.builder()
                        .name("GoogleUser")
                        .email(email)
                        .password("")              // no password for OAuth user
                        .authToken(UUID.randomUUID().toString())
                        .role(User.Role.CUSTOMER)
                        .region("Unknown")
                        .loyaltyPoints(0)
                        .verified(true)
                        .build()
        );

        // refresh token on each sign-in
        user.setAuthToken(UUID.randomUUID().toString());
        users.save(user);
        return user;
    }
}
