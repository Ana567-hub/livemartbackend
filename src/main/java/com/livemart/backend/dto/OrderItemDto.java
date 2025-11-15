package com.livemart.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItemDto {
    private String name;
    private Integer qty;
    private Double unit_price;
    private Long product_id;
}
