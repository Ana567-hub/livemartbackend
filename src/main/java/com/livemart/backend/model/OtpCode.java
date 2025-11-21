package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "otp_codes", indexes = {@Index(columnList = "email")})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OtpCode {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String code;

    private Instant createdAt;
    private Instant expiresAt;
}
