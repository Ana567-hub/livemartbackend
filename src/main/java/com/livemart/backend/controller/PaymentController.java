package com.livemart.backend.controller;

import com.livemart.backend.model.Payment;
import com.livemart.backend.repository.PaymentRepository;
import com.livemart.backend.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    // ===============================
    // POST /api/v1/payments
    // ===============================
    @PostMapping("/payments")
    public ResponseEntity<?> createPayment(@RequestBody Map<String, Object> body, Principal principal) {
        try {
            Object orderIdObj = body.get("orderId");
            Object amountObj = body.get("amount");
            Object methodObj = body.get("method");
            Object isOfflineObj = body.get("isOffline");

            if (orderIdObj == null) return ResponseEntity.badRequest().body(Map.of("error", "orderId required"));

            Long orderId = Long.valueOf(orderIdObj.toString());
            Double amount = amountObj == null ? null : Double.valueOf(amountObj.toString());
            String method = methodObj == null ? "unknown" : methodObj.toString();
            Boolean isOffline = isOfflineObj == null ? Boolean.FALSE : Boolean.valueOf(isOfflineObj.toString());

            var order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new IllegalArgumentException("order_not_found"));

            boolean exists = !paymentRepository.findByOrderId(orderId).isEmpty();
            if (exists) {
                return ResponseEntity.status(409).body(Map.of("error", "payment_already_exists_for_order"));
            }

            Payment p = Payment.builder()
                    .order(order)
                    .amount(amount == null ? (order.getTotalAmount() == null ? 0.0 : order.getTotalAmount()) : amount)
                    .method(method)
                    .isOffline(isOffline)
                    .status(isOffline ? "COD_PENDING" : "PAID")
                    .createdAt(Instant.now())
                    .build();

            Payment saved = paymentRepository.save(p);
            return ResponseEntity.status(201).body(Map.of("id", saved.getId()));

        } catch (IllegalArgumentException ia) {
            return ResponseEntity.badRequest().body(Map.of("error", ia.getMessage()));
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(500).body(Map.of("error", "server_error", "detail", ex.getMessage()));
        }
    }

    // ===============================
    // GET /api/v1/payments/{orderId}
    // Fetch payment details for one order
    // ===============================
    @GetMapping("/payments/{orderId}")
    public ResponseEntity<?> getPaymentByOrderId(@PathVariable Long orderId) {

        List<Payment> list = paymentRepository.findByOrderId(orderId);

        if (list.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("error", "payment_not_found"));
        }

        return ResponseEntity.ok(list.get(0)); // one per order (unique)
    }

    // ===============================
    // GET /api/v1/payments
    // Fetch ALL payments (admin use)
    // ===============================
    @GetMapping("/payments")
    public ResponseEntity<?> listAllPayments() {
        return ResponseEntity.ok(paymentRepository.findAll());
    }
}

