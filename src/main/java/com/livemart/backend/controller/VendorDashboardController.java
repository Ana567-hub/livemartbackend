package com.livemart.backend.controller;

import com.livemart.backend.dto.VendorOrderSummaryDto;
import com.livemart.backend.service.VendorOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vendors")
@RequiredArgsConstructor
public class VendorDashboardController {

    private final VendorOrderService vendorOrderService;

    /**
     * GET /api/v1/vendors/{vendorName}/orders
     * Example: /api/v1/vendors/Acme+Foods/orders
     */
    @GetMapping("/{vendorName}/orders")
    public ResponseEntity<List<VendorOrderSummaryDto>> listVendorOrders(@PathVariable String vendorName) {
        List<VendorOrderSummaryDto> list = vendorOrderService.listForVendor(vendorName);
        return ResponseEntity.ok(list);
    }
}
