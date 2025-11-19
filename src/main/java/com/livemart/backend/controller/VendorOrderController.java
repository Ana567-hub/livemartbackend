package com.livemart.backend.controller;

import com.livemart.backend.dto.VendorOrderSummaryDto;
import com.livemart.backend.service.VendorOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vendor-orders")
@RequiredArgsConstructor
public class VendorOrderController {

    private final VendorOrderService service;

    @GetMapping
    public List<VendorOrderSummaryDto> listForVendor(@RequestParam String vendor) {
        // Example: /api/v1/vendor-orders?vendor=SpiceCo
        return service.listForVendor(vendor);
    }
}
