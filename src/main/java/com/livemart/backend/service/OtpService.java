package com.livemart.backend.service;

import com.livemart.backend.model.Otp;
import com.livemart.backend.model.User;
import com.livemart.backend.repository.OtpRepository;
import com.livemart.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpRepository otps;
    private final UserRepository users;

    private static final int EXPIRE_MINUTES = 10;

    @Transactional
    public int generateOtp(String email) {
        if (email == null) throw new IllegalArgumentException("email required");
        final String emailLc = email.toLowerCase().trim();

        int code = 100000 + new Random().nextInt(900000);

        Otp otp = Otp.builder()
                .email(emailLc)
                .code(code)
                .createdAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(EXPIRE_MINUTES * 60L))
                .used(false)
                .build();

        otps.save(otp);

        // return the code in dev so you can test
        return code;
    }

    @Transactional
    public User verifyOtp(String email, Integer code) {
        if (email == null || code == null) throw new IllegalArgumentException("email & code required");
        final String emailLc = email.toLowerCase().trim();

        Optional<Otp> latest = otps.findTopByEmailOrderByCreatedAtDesc(emailLc);
        if (latest.isEmpty()) throw new IllegalArgumentException("OTP not found for email");

        Otp otp = latest.get();

        if (otp.getUsed() != null && otp.getUsed()) throw new IllegalArgumentException("OTP already used");

        if (otp.getExpiresAt() == null || otp.getExpiresAt().isBefore(Instant.now()))
            throw new IllegalArgumentException("OTP expired");

        if (!otp.getCode().equals(code)) throw new IllegalArgumentException("Invalid OTP");

        otp.setUsed(true);
        otps.save(otp);

        // find or create user. Use User.Role (enum inside User class)
        User user = users.findByEmailIgnoreCase(emailLc)
                .orElseGet(() -> {
                    User u = User.builder()
                            .email(emailLc)
                            .name("User-" + code)
                            .password("") // OTP login => no password
                            .role(User.Role.CUSTOMER)   // IMPORTANT: use User.Role
                            .region("Unknown")
                            .loyaltyPoints(0)
                            .verified(true)
                            .authToken(java.util.UUID.randomUUID().toString())
                            .build();
                    return users.save(u);
                });

        user.setVerified(true);
        user.setAuthToken(java.util.UUID.randomUUID().toString());
        users.save(user);

        return user;
    }
}