package com.livemart.backend.dto;

import lombok.Data;

@Data
public class UserUpdateRequest {

    private String name;
    private String region;
    private String password;

    // ADD THIS TO FIX THE ERROR
    private String role; // CUSTOMER | RETAILER | WHOLESALER
}



