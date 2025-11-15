package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="users", indexes = {
        @Index(name="idx_users_email_unique", columnList="email", unique=true)
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @Column(nullable=false) private String name;
    @Column(nullable=false, unique=true) private String email;

    private String region;
    private Integer loyaltyPoints;

    // for password auth (we already have PasswordEncoder bean)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private Role role;

    public enum Role { CUSTOMER, ADMIN }
}
