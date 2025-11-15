package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="orders")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Long userId;                 // TEMP: scalar user until JWT

    @Column(nullable=false)
    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private OrderStatus status;          // PENDING | PAID | COD_PENDING | CANCELLED

    private Instant createdAt;

    // request metadata
    private Long addressId;
    private String paymentMethod;        // "card" | "upi" | "cod"
    private Boolean offline;             // is_offline

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();
}

