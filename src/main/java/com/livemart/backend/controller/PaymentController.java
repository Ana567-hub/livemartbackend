package com.livemart.backend.controller;

import com.livemart.backend.dto.PaymentCreateRequest;
import com.livemart.backend.dto.PaymentDto;
import com.livemart.backend.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    /**
     * Create or update a payment for an order.
     * POST /api/v1/payments/confirm
     */
    @PostMapping("/payments/confirm")
    public PaymentDto confirm(@RequestBody PaymentCreateRequest req) {
        return paymentService.confirm(req);
    }

    /**
     * Get payment by orderId.
     * GET /api/v1/payments/{orderId}
     */
    @GetMapping("/payments/{orderId}")
    public PaymentDto get(@PathVariable Long orderId) {
        return paymentService.get(orderId);
    }
}


