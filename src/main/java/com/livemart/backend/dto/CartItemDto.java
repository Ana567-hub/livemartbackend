package com.livemart.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CartItemDto {
    private Long cart_item_id;
    private Long product_id;
    private String name;
    private Double unit_price;
    private Integer qty;
    private Double line_total;
    private String vendor;
}

