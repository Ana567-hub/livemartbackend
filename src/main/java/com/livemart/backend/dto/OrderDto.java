package com.livemart.backend.dto;

import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
public class OrderDto {
    private Long orderId;
    private String status;
    private Double amount;
    private Instant deliveryDate;
    private Long deliveryAddressId;
    private List<OrderItemDto> items;
}


