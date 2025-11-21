package com.livemart.backend.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class VendorOrderSummaryDto {
    private Long order_id;
    private String status;
    private Double amount;
    private String customer_name;
    private String customer_email;
    private Instant created_at;
}