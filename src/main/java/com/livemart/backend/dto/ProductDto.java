package com.livemart.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProductDto {
    private Long id; private String name; private String category; private String unit;
    private Double price; private String region; private String vendor; private Integer stock;
    private String description;
}

