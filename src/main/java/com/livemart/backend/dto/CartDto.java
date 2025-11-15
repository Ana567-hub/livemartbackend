package com.livemart.backend.dto;

import lombok.*;
import java.util.List;
import java.util.Map;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CartDto {
    private List<CartItemDto> items;
    private Double subtotal;
    // optional fields per your contract
    private Map<String, Double> vendor_split;
    private Double savings; // keep null for now
}

