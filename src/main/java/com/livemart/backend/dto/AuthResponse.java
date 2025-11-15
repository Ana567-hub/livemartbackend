package com.livemart.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AuthResponse {
    private String token;    // UUID token
    private UserMeDto user;  // basic user info
}
