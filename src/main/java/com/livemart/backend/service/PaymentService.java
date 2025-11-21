package com.livemart.backend.service;

import com.livemart.backend.model.Payment;

public interface PaymentService {

    /**
     * Create a payment record for an order (simple placeholder).
     * Returns the saved Payment.
     */
    Payment createPayment(Long orderId, String method, boolean isOffline, Double amount);

    /**
     * Get payment by id.
     */
    Payment getPayment(Long paymentId);
}


