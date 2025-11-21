package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to Order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    // Link to Product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // ------- SNAPSHOTS (VERY IMPORTANT) -------

    @Column(nullable = false)
    private String productNameSnapshot;

    @Column(nullable = false)
    private String vendorSnapshot;

    @Column(nullable = false)
    private Double unitPriceSnapshot;

    // Quantity bought
    @Column(nullable = false)
    private Integer quantity;
}


