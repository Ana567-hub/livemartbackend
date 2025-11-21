package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "products")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    // new fields:
    private Instant availableFrom;     // when product becomes available
    private Boolean proxyAvailable;    // for wholesaler -> retailer flows
    private String vendorName;         // duplicate of vendor but clearer

    // convenience
    public boolean isInStock() { return stock != null && stock > 0; }
}