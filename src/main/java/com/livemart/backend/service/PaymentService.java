package com.livemart.backend.service;

import com.livemart.backend.dto.PaymentCreateRequest;
import com.livemart.backend.dto.PaymentDto;
import com.livemart.backend.dto.PaymentDto;
import com.livemart.backend.model.Order;
import com.livemart.backend.model.Payment;
import com.livemart.backend.repository.OrderRepository;
import com.livemart.backend.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private static final Set<String> ALLOWED_METHODS = Set.of("card", "upi", "cod");

    private final PaymentRepository payments;
    private final OrderRepository orders;

    @Transactional
    public PaymentDto confirm(PaymentCreateRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("request must not be null");
        }
        if (req.getOrderId() == null) {
            throw new IllegalArgumentException("orderId is required");
        }
        String method = normalizeMethod(req.getMethod());
        if (!ALLOWED_METHODS.contains(method)) {
            throw new IllegalArgumentException("method must be one of " + ALLOWED_METHODS);
        }

        // 1) Load order
        Order order = orders.findById(req.getOrderId())
                .orElseThrow(() -> new NoSuchElementException("order not found"));

        // 2) Decide payment status (keep Payment.status as String; do NOT touch Order.status enum)
        boolean offline = isOffline(req);
        String newStatus = offline ? "COD_PENDING" : "PAID";

        // 3) Upsert payment for this order
        Payment payment = payments.findByOrderId(order.getId()).orElse(null);
        if (payment == null) {
            payment = Payment.builder()
                    .order(order)
                    .amount(order.getTotalAmount())   // assumes your Order has getTotalAmount()
                    .method(method)
                    .isOffline(offline)
                    .status(newStatus)
                    .createdAt(Instant.now())
                    .build();
        } else {
            payment.setMethod(method);
            payment.setIsOffline(offline);
            payment.setStatus(newStatus);
            payment.setAmount(order.getTotalAmount());
            if (payment.getCreatedAt() == null) {
                payment.setCreatedAt(Instant.now());
            }
        }
        payments.save(payment);

        // 4) Do NOT modify order.status (enum) as requested

        return toDto(payment);
    }

    @Transactional(readOnly = true)
    public PaymentDto get(Long orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("orderId is required");
        }
        Payment p = payments.findByOrderId(orderId)
                .orElseThrow(() -> new NoSuchElementException("payment not found for order"));
        return toDto(p);
    }

    // ---------- helpers ----------

    private static boolean isOffline(PaymentCreateRequest req) {
        // works for both Boolean and primitive boolean fields via Lombok
        // Prefer getIsOffline() if the field is Boolean isOffline;
        // If your DTO has primitive boolean with getter isOffline(), this still works via auto-unboxing.
        Boolean b = req.getIsOffline();
        return b != null && b;
    }

    private static String normalizeMethod(String method) {
        return method == null ? "" : method.trim().toLowerCase(Locale.ROOT);
    }

    private static PaymentDto toDto(Payment p) {
        return PaymentDto.builder()
                .order_id(p.getOrder().getId())
                .amount(p.getAmount())
                .method(p.getMethod())
                .is_offline(p.getIsOffline())
                .status(p.getStatus())
                .timestamp(p.getCreatedAt())
                .build();
    }
}



