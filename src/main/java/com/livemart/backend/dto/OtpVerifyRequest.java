package com.livemart.backend.dto;

import lombok.Data;

@Data
public class OtpVerifyRequest {
    private String email;
    private String code;
}
