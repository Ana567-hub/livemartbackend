
package com.livemart.backend.service;

import com.livemart.backend.dto.VendorOrderSummaryDto;
import com.livemart.backend.model.Order;
import com.livemart.backend.model.OrderItem;
import com.livemart.backend.model.User;
import com.livemart.backend.repository.OrderRepository;
import com.livemart.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VendorOrderService {

    private final OrderRepository orders;
    private final UserRepository users;

    public List<VendorOrderSummaryDto> listForVendor(String vendorName) {
        if (vendorName == null || vendorName.isBlank()) {
            return List.of();
        }
        String vendorLower = vendorName.trim().toLowerCase();

        List<Order> all = orders.findAll();  // all orders for now

        List<VendorOrderSummaryDto> result = new ArrayList<>();

        for (Order o : all) {
            if (o.getItems() == null || o.getItems().isEmpty()) continue;

            boolean hasVendorItem = o.getItems().stream().anyMatch(it -> {
                String v = it.getVendorSnapshot();
                if ((v == null || v.isBlank()) && it.getProduct() != null) {
                    v = it.getProduct().getVendor();
                }
                return v != null && v.trim().toLowerCase().equals(vendorLower);
            });

            if (!hasVendorItem) continue;

            // compute amount safely
            double amount = (o.getTotalAmount() != null)
                    ? o.getTotalAmount()
                    : o.getItems().stream()
                    .mapToDouble(this::lineTotalSafe)
                    .sum();

            // fetch customer info
            String customerName = null;
            String customerEmail = null;
            if (o.getUserId() != null) {
                Optional<User> uOpt = users.findById(o.getUserId());
                if (uOpt.isPresent()) {
                    User u = uOpt.get();
                    customerName = u.getName();
                    customerEmail = u.getEmail();
                }
            }

            VendorOrderSummaryDto dto = VendorOrderSummaryDto.builder()
                    .order_id(o.getId())
                    .status(o.getStatus() != null ? o.getStatus().name() : null)
                    .amount(amount)
                    .customer_name(customerName)
                    .customer_email(customerEmail)
                    .created_at(o.getCreatedAt())
                    .build();

            result.add(dto);
        }

        // newest first
        return result.stream()
                .sorted((a, b) -> {
                    if (a.getCreated_at() == null || b.getCreated_at() == null) return 0;
                    return b.getCreated_at().compareTo(a.getCreated_at());
                })
                .collect(Collectors.toList());
    }

    private double lineTotalSafe(OrderItem it) {
        int qty = it.getQuantity() != null ? it.getQuantity() : 0;
        double price = it.getUnitPriceSnapshot() != null ? it.getUnitPriceSnapshot() : 0.0;
        return qty * price;
    }
}
