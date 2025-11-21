package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "payments", indexes = {
        @Index(name = "idx_payments_order", columnList = "order_id", unique = true)
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Payment {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    @JsonIgnore
    private Order order;

    @Column(nullable = false)
    private Double amount;

    /**
     * "card" | "upi" | "cod"
     */
    @Column(nullable = false, length = 16)
    private String method;

    /**
     * true for COD; false for online
     */
    @Column(nullable = false)
    private Boolean isOffline;

    /**
     * "PENDING" | "PAID" | "FAILED" | "COD_PENDING"
     */
    @Column(nullable = false, length = 24)
    private String status;

    @Column(nullable = false)
    private Instant createdAt;
}

