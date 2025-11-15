package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="user_tokens", indexes = {
        @Index(name="idx_user_tokens_token_unique", columnList="token", unique=true),
        @Index(name="idx_user_tokens_user", columnList="userId")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserToken {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @Column(nullable=false) private Long userId;

    @Column(nullable=false, unique=true, length=64)
    private String token;  // UUID string

    @Column(nullable=false)
    private Instant expiresAt;
}

