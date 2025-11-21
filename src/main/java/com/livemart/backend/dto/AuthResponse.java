package com.livemart.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor  // <-- THIS MAKES THE CONSTRUCTOR PUBLIC
public class AuthResponse {

    private String token;
    private UserDto user;
}
