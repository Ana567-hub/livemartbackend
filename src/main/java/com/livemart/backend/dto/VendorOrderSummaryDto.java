package com.livemart.backend.dto;

import lombok.*;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorOrderSummaryDto {
    private Long order_id;
    private String status;          // PENDING | PAID | COD_PENDING | CANCELLED
    private Double amount;

    private String customer_name;   // from User.name if available
    private String customer_email;  // from User.email if available

    private Instant created_at;
}