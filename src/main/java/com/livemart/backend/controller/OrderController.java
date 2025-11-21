package com.livemart.backend.controller;

import com.livemart.backend.dto.OrderCreateRequest;
import com.livemart.backend.dto.OrderResponse;
import com.livemart.backend.model.Order;
import com.livemart.backend.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    private Long resolveUserId(Principal principal, HttpServletRequest req) {
        if (principal != null) {
            try {
                return Long.valueOf(principal.getName());
            } catch (Exception ignored) {}
        }
        String header = req.getHeader("X-User-Id");
        if (header != null && !header.isBlank()) {
            try {
                return Long.valueOf(header.trim());
            } catch (Exception ignored) {}
        }
        return null;
    }

    @PostMapping("/orders")
    public ResponseEntity<Object> createOrder(
            @Valid @RequestBody OrderCreateRequest body,
            Principal principal,
            HttpServletRequest request) {

        try {
            Long userId = resolveUserId(principal, request);

            if (body.getItems() == null || body.getItems().isEmpty()) {

                if (userId == null) {
                    return ResponseEntity.status(401).body(
                            java.util.Map.of("error", "authentication_required"));
                }

                Order o = orderService.createOrderFromCart(
                        userId,
                        body.getDeliveryAddressId(),
                        body.getDeliveryDate(),
                        body.getPaymentMethod(),
                        body.getIsOffline()
                );

                return ResponseEntity.status(201).body(OrderResponse.from(o));
            }

            Order o = orderService.createOrderFromItems(userId, body);
            return ResponseEntity.status(201).body(OrderResponse.from(o));

        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(500).body(
                    java.util.Map.of(
                            "error", ex.getMessage() == null ? "unknown_error" : ex.getMessage()
                    )
            );
        }
    }

    @GetMapping("/orders")
    public ResponseEntity<Object> listOrders(Principal principal, HttpServletRequest req) {
        Long userId = resolveUserId(principal, req);
        if (userId == null)
            return ResponseEntity.status(401).body(java.util.Map.of("error", "authentication_required"));

        List<Order> orders = orderService.listOrdersForUser(userId);
        return ResponseEntity.ok(
                orders.stream().map(OrderResponse::from).collect(Collectors.toList())
        );
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<?> getOrder(@PathVariable Long id,
                                      Principal principal,
                                      HttpServletRequest req) {
        Long userId = resolveUserId(principal, req);
        if (userId == null) {
            return ResponseEntity.status(401).body(java.util.Map.of("error", "authentication_required"));
        }

        // avoid building different generic ResponseEntity inside Optional pipeline
        java.util.Optional<com.livemart.backend.model.Order> opt = orderService.getOrderForUser(userId, id);
        if (opt.isEmpty()) {
            return ResponseEntity.status(404).body(java.util.Map.of("error", "not_found"));
        }

        com.livemart.backend.model.Order order = opt.get();
        com.livemart.backend.dto.OrderResponse.Resp resp = com.livemart.backend.dto.OrderResponse.from(order);
        return ResponseEntity.ok(resp);
    }


    @PostMapping("/orders/{id}/cancel")
    public ResponseEntity<Object> cancelOrder(@PathVariable Long id,
                                              Principal principal,
                                              HttpServletRequest req) {

        Long userId = resolveUserId(principal, req);
        if (userId == null)
            return ResponseEntity.status(401).body(java.util.Map.of("error", "authentication_required"));

        try {
            Order o = orderService.cancelOrder(userId, id);
            return ResponseEntity.ok(OrderResponse.from(o));

        } catch (Exception ex) {
            return ResponseEntity.status(400).body(
                    java.util.Map.of(
                            "error", ex.getMessage() == null ? "unknown_error" : ex.getMessage()
                    )
            );
        }
    }
}


