package com.livemart.backend.dto;

import lombok.*;
import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PaymentDto {
    private Long order_id;
    private Double amount;
    private String method;     // "card" | "upi" | "cod"
    private Boolean is_offline;
    private String status;     // "PENDING" | "PAID" | "FAILED" | "COD_PENDING"
    private Instant timestamp;
}

