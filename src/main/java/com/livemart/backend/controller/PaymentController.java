
package com.livemart.backend.controller;

import com.livemart.backend.dto.PaymentCreateRequest;
import com.livemart.backend.dto.PaymentDto;
import com.livemart.backend.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping
    public PaymentDto confirm(@Valid @RequestBody PaymentCreateRequest req) {
        return service.confirm(req);
    }

    @GetMapping("/{orderId}")
    public PaymentDto get(@PathVariable Long orderId) {
        return service.get(orderId);
    }
}
