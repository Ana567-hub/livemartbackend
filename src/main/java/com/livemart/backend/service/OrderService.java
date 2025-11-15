package com.livemart.backend.service;

import com.livemart.backend.dto.OrderCreateRequest;
import com.livemart.backend.dto.OrderDto;
import com.livemart.backend.dto.OrderItemDto;
import com.livemart.backend.model.*;
import com.livemart.backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orders;
    private final OrderItemRepository orderItems;
    private final CartRepository carts;
    private final CartItemRepository cartItems;
    private final ProductRepository products;

    @Transactional
    public OrderDto checkout(Long userId, OrderCreateRequest req) {
        // 1) Load or create cart
        Cart cart = carts.findByUserId(userId).orElseGet(() -> {
            Cart c = Cart.builder().userId(userId).createdAt(Instant.now()).build();
            return carts.save(c);
        });
        if (cart.getItems().isEmpty()) {
            throw new IllegalArgumentException("cart is empty");
        }

        // 2) Build order & copy items with snapshots
        OrderStatus status;
        boolean offline = Boolean.TRUE.equals(req.getIsOffline());
        String pm = req.getPaymentMethod().toLowerCase(Locale.ROOT);

        if (offline || "cod".equals(pm)) {
            status = OrderStatus.COD_PENDING;
            offline = true;
            pm = "cod";
        } else if ("card".equals(pm) || "upi".equals(pm)) {
            status = OrderStatus.PAID; // payment approved outside scope for now
        } else {
            status = OrderStatus.PENDING;
        }

        Order order = Order.builder()
                .userId(userId)
                .status(status)
                .createdAt(Instant.now())
                .addressId(req.getAddressId())
                .paymentMethod(pm)
                .offline(offline)
                .totalAmount(0.0) // set after items copied
                .build();

        List<OrderItem> newItems = new ArrayList<>();
        double total = 0.0;

        for (CartItem ci : cart.getItems()) {
            Product p = ci.getProduct();
            int qty = ci.getQuantity();
            double unit = ci.getUnitPriceSnapshot();
            total += unit * qty;

            // reduce stock now (and add back on cancel)
            if (p.getStock() != null) {
                p.setStock(Math.max(0, p.getStock() - qty));
                products.save(p);
            }

            OrderItem oi = OrderItem.builder()
                    .order(order)
                    .product(p)
                    .quantity(qty)
                    .unitPriceSnapshot(unit)
                    .nameSnapshot(p.getName())
                    .vendorSnapshot(p.getVendor())
                    .build();
            newItems.add(oi);
        }

        order.setItems(newItems);
        order.setTotalAmount(total);
        Order saved = orders.save(order);

        // 3) Clear the cart
        for (CartItem ci : new ArrayList<>(cart.getItems())) {
            cart.getItems().remove(ci);
            cartItems.delete(ci);
        }
        carts.save(cart);

        return toDto(saved);
    }

    @Transactional(readOnly = true)
    public List<OrderDto> list(Long userId) {
        return orders.findByUserIdOrderByCreatedAtDesc(userId)
                .stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public OrderDto get(Long userId, Long orderId) {
        Order order = orders.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new NoSuchElementException("order not found"));
        return toDto(order);
    }

    @Transactional
    public OrderDto cancel(Long userId, Long orderId) {
        Order order = orders.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new NoSuchElementException("order not found"));

        if (!(order.getStatus() == OrderStatus.PENDING || order.getStatus() == OrderStatus.COD_PENDING)) {
            throw new IllegalStateException("cannot cancel this order");
        }

        // add stock back
        for (OrderItem oi : order.getItems()) {
            Product p = oi.getProduct();
            if (p.getStock() != null) {
                p.setStock(p.getStock() + oi.getQuantity());
                products.save(p);
            }
        }

        order.setStatus(OrderStatus.CANCELLED);
        return toDto(orders.save(order));
    }

    private OrderDto toDto(Order order) {
        List<OrderItemDto> items = order.getItems().stream().map(oi ->
                OrderItemDto.builder()
                        .name(oi.getNameSnapshot() != null ? oi.getNameSnapshot() : oi.getProduct().getName())
                        .qty(oi.getQuantity())
                        .unit_price(oi.getUnitPriceSnapshot())
                        .product_id(oi.getProduct().getId())
                        .build()
        ).collect(Collectors.toList());

        Map<String, Double> vendorSplit = order.getItems().stream()
                .collect(Collectors.groupingBy(
                        oi -> {
                            String v = oi.getVendorSnapshot();
                            if (v == null && oi.getProduct() != null) v = oi.getProduct().getVendor();
                            return v == null ? "Unknown" : v;
                        },
                        Collectors.summingDouble(oi -> oi.getUnitPriceSnapshot() * oi.getQuantity())
                ));

        // simple timeline stub for now
        List<String> timeline = List.of(
                "Order created",
                order.getStatus() == OrderStatus.PAID ? "Payment captured" :
                        order.getStatus() == OrderStatus.COD_PENDING ? "Awaiting COD" :
                                order.getStatus() == OrderStatus.CANCELLED ? "Order cancelled" : "Pending"
        );

        return OrderDto.builder()
                .order_id(order.getId())
                .status(order.getStatus().name())
                .amount(order.getTotalAmount())
                .items(items)
                .vendor_split(vendorSplit)
                .created_at(order.getCreatedAt())
                .address_id(order.getAddressId())
                .payment_method(order.getPaymentMethod())
                .is_offline(Boolean.TRUE.equals(order.getOffline()))
                .timeline(timeline)
                .build();
    }
}

