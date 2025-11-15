package com.livemart.backend.controller;

import com.livemart.backend.dto.CartDto;
import com.livemart.backend.dto.CartItemCreateRequest;
import com.livemart.backend.dto.CartItemUpdateRequest;
import com.livemart.backend.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CartController {
    private final CartService service;

    private Long userIdFromHeader(String header) {
        if (header == null || header.isBlank()) return 1L;
        return Long.parseLong(header);
    }

    @GetMapping({"/cart", "/cart/"})
    public CartDto view(@RequestHeader(value="X-User-Id", required=false) String userHeader) {
        return service.view(userIdFromHeader(userHeader));
    }

    @PostMapping("/cart/items")
    public CartDto add(@RequestHeader(value="X-User-Id", required=false) String userHeader,
                       @Valid @RequestBody CartItemCreateRequest req) {
        return service.addItem(userIdFromHeader(userHeader), req.getProductId(), req.getQty());
    }

    @PutMapping("/cart/items/{cartItemId}")
    public CartDto update(@RequestHeader(value="X-User-Id", required=false) String userHeader,
                          @PathVariable Long cartItemId,
                          @Valid @RequestBody CartItemUpdateRequest req) {
        return service.updateQty(userIdFromHeader(userHeader), cartItemId, req.getQty());
    }


    @DeleteMapping("/cart/items/{cartItemId}")
    public CartDto delete(@RequestHeader(value="X-User-Id", required=false) String userHeader,
                          @PathVariable Long cartItemId) {
        return service.deleteItem(userIdFromHeader(userHeader), cartItemId);
    }
}



