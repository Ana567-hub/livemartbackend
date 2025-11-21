package com.livemart.backend.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ProductDto {
    private Long id;
    private String name;
    private String category;
    private String unit;
    private Double price;
    private Integer stock;
    private Integer caloriesPer100g;
    private String description;
    private String region;
    private String vendor;
    private Instant availableFrom;
    private Boolean proxyAvailable;
    private String vendorName;
}
