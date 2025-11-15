package com.livemart.backend.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PaymentCreateRequest {

    @NotNull
    private Long orderId;

    @NotBlank
    private String method;    // "card" | "upi" | "cod"

    @NotNull
    private Boolean isOffline;  // true for COD, false otherwise
}

