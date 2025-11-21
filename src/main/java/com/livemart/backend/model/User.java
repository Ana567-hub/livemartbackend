package com.livemart.backend.model;

import com.livemart.backend.dto.UserDto;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {

    // -----------------------------
    // ENUM ROLE (THIS IS THE ONLY ONE!)
    // -----------------------------
    public enum Role {
        CUSTOMER,
        RETAILER,
        WHOLESALER
    }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String authToken;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String region;

    @Column(nullable = false)
    private Integer loyaltyPoints = 0;

    private Boolean verified = false;

    public UserDto toDto() {
        return UserDto.builder()
                .id(this.id)
                .name(this.name)
                .email(this.email)
                .role(this.role == null ? null : this.role.name())
                .region(this.region)
                .loyaltyPoints(this.loyaltyPoints)
                .verified(this.verified)
                .build();
    }
}