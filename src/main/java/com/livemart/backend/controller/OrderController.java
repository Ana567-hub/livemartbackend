package com.livemart.backend.controller;

import com.livemart.backend.dto.OrderCreateRequest;
import com.livemart.backend.dto.OrderDto;
import com.livemart.backend.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    private Long userIdFromHeader(String header) {
        return (header == null || header.isBlank()) ? 1L : Long.parseLong(header);
    }

    // 1) CREATE (checkout)
    @PostMapping("/orders")
    public OrderDto checkout(@RequestHeader(value="X-User-Id", required=false) String userHeader,
                             @Valid @RequestBody OrderCreateRequest req) {
        return service.checkout(userIdFromHeader(userHeader), req);
    }

    // 2) LIST my orders
    @GetMapping("/orders")
    public List<OrderDto> list(@RequestHeader(value="X-User-Id", required=false) String userHeader) {
        return service.list(userIdFromHeader(userHeader));
    }

    // 3) GET one order
    @GetMapping("/orders/{orderId}")
    public OrderDto get(@RequestHeader(value="X-User-Id", required=false) String userHeader,
                        @PathVariable Long orderId) {
        return service.get(userIdFromHeader(userHeader), orderId);
    }

    // 4A) CANCEL (business endpoint that returns the updated order)
    @PostMapping("/orders/{orderId}/cancel")
    public OrderDto cancelReturningOrder(@RequestHeader(value="X-User-Id", required=false) String userHeader,
                                         @PathVariable Long orderId) {
        return service.cancel(userIdFromHeader(userHeader), orderId);
    }

    // 4B) CANCEL (REST-y DELETE that returns 204 No Content)
    @DeleteMapping("/orders/{orderId}")
    public void cancelNoContent(@RequestHeader(value="X-User-Id", required=false) String userHeader,
                                @PathVariable Long orderId) {
        service.cancel(userIdFromHeader(userHeader), orderId);
    }
}




