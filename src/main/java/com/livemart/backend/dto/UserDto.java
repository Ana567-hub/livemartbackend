package com.livemart.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String role;         // String name of Role enum
    private String region;
    private Integer loyaltyPoints;
    private Boolean verified;
}

