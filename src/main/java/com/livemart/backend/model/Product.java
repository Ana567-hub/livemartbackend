package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="products")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    private String category;
    private String unit;
    @Column(nullable=false) private Double price;
    private String region;
    private String vendor;
    private Integer stock;
    private Integer caloriesPer100g;
    @Column(length=1000) private String description;
}
