package com.livemart.backend.dto;

import com.livemart.backend.model.Order;
import com.livemart.backend.model.OrderItem;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

public class OrderResponse {

    @Builder
    @Getter
    public static class Item {
        private Long id;
        private Long productId;
        private String productName;
        private String vendorName;
        private Double unitPrice;
        private Integer quantity;
        private Double lineTotal;
    }

    @Builder
    @Getter
    public static class Resp {
        private Long id;
        private Long userId;
        private Double totalAmount;
        private String status;   // status is a String in your DB
        private Long deliveryAddressId;
        private Instant deliveryDate;
        private Instant createdAt;
        private List<Item> items;
    }

    public static Resp from(Order o) {

        List<Item> items = (o.getItems() == null) ? List.of() :
                o.getItems().stream().map(it -> Item.builder()
                        .id(it.getId())
                        .productId(it.getProduct() != null ? it.getProduct().getId() : null)
                        .productName(it.getProductNameSnapshot())   // FIXED
                        .vendorName(it.getVendorSnapshot())         // FIXED
                        .unitPrice(it.getUnitPriceSnapshot())
                        .quantity(it.getQuantity())
                        .lineTotal(
                                (it.getUnitPriceSnapshot() == null ? 0.0 : it.getUnitPriceSnapshot())
                                        * (it.getQuantity() == null ? 0 : it.getQuantity()))
                        .build()
                ).collect(Collectors.toList());

        return Resp.builder()
                .id(o.getId())
                .userId(o.getUserId())
                .totalAmount(o.getTotalAmount())
                .status(o.getStatus())                  // FIXED (no .name())
                .deliveryAddressId(o.getDeliveryAddressId())
                .deliveryDate(o.getDeliveryDate())
                .createdAt(o.getCreatedAt())
                .items(items)
                .build();
    }
}



