package com.livemart.backend.dto;

import lombok.Data;

@Data
public class OrderItemDto {
    private Long productId;
    private String name;
    private Integer qty;
    private Double unitPrice;
    private Double lineTotal;
}

