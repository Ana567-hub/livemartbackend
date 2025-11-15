package com.livemart.backend.dto;

import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderDto {
    private Long order_id;
    private String status;          // PENDING|PAID|COD_PENDING|CANCELLED
    private Double amount;
    private List<OrderItemDto> items;
    private Map<String, Double> vendor_split;

    // extras
    private Instant created_at;
    private Long address_id;
    private String payment_method;
    private Boolean is_offline;
    private List<String> timeline;  // simple stub for now
}

