package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="price_history",
        indexes = @Index(name="idx_item_vendor_ts", columnList="item,vendor,ts"))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PriceHistory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String item;
    @Column(nullable=false) private String vendor;
    @Column(nullable=false) private Instant ts;
    @Column(nullable=false) private Double price;
}

