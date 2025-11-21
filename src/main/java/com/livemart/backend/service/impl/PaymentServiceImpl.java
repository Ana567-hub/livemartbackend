package com.livemart.backend.service.impl;

import com.livemart.backend.model.Order;
import com.livemart.backend.model.Payment;
import com.livemart.backend.repository.OrderRepository;
import com.livemart.backend.repository.PaymentRepository;
import com.livemart.backend.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository payments;
    private final OrderRepository orders;

    @Override
    @Transactional
    public Payment createPayment(Long orderId, String method, boolean isOffline, Double amount) {
        Order order = orders.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));

        Payment p = new Payment();
        p.setOrder(order);
        p.setAmount(amount == null ? (order.getTotalAmount() == null ? 0.0 : order.getTotalAmount()) : amount);
        p.setMethod(method == null ? "unknown" : method);
        p.setIsOffline(isOffline);
        // For now all created payments start as PENDING; external flow can mark as PAID
        p.setStatus("PENDING");
        p.setCreatedAt(Instant.now());

        return payments.save(p);
    }

    @Override
    public Payment getPayment(Long paymentId) {
        return payments.findById(paymentId)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found: " + paymentId));
    }
}
