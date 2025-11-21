package com.livemart.backend.service.impl;

import com.livemart.backend.dto.OrderCreateRequest;
import com.livemart.backend.dto.OrderItemRequest;
import com.livemart.backend.model.*;
import com.livemart.backend.repository.*;
import com.livemart.backend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;

    // ---- create order from explicit items in request ----
    @Override
    @Transactional
    public Order createOrderFromItems(Long userId, OrderCreateRequest request) {
        // require user if business requires it
        // but keep tolerant: allow null userId (guest) — just set userId null
        List<OrderItemRequest> items = request.getItems() == null ? List.of() : request.getItems();

        if (items.isEmpty()) {
            throw new IllegalStateException("No items provided");
        }

        // Build order
        Order order = Order.builder()
                .userId(userId)
                .status("CREATED")
                .deliveryAddressId(request.getDeliveryAddressId())
                .deliveryDate(request.getDeliveryDate() != null
                        ? request.getDeliveryDate().atStartOfDay(ZoneOffset.UTC).toInstant()
                        : null)
                .createdAt(Instant.now())
                .items(new ArrayList<>())
                .build();

        double total = 0.0;
        for (OrderItemRequest req : items) {
            if (req.getProductId() == null || req.getQuantity() == null) {
                throw new IllegalArgumentException("productId and quantity required for each item");
            }
            Product product = productRepository.findById(req.getProductId())
                    .orElseThrow(() -> new IllegalArgumentException("Product not found: " + req.getProductId()));

            int qty = req.getQuantity();
            double unitPrice = product.getPrice() == null ? 0.0 : product.getPrice();
            double lineTotal = unitPrice * qty;
            total += lineTotal;

            OrderItem item = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .productNameSnapshot(product.getName())
                    .vendorSnapshot(product.getVendorName() != null ? product.getVendorName() : product.getVendor())
                    .unitPriceSnapshot(unitPrice)
                    .quantity(qty)
                    .build();

            order.getItems().add(item);
        }

        order.setTotalAmount(total);
        Order saved = orderRepository.save(order);

        // ensure items persisted (cascade should handle it if mapping correct). To be safe:
        if (saved.getItems() != null && !saved.getItems().isEmpty()) {
            for (OrderItem it : saved.getItems()) {
                it.setOrder(saved);
            }
            orderItemRepository.saveAll(saved.getItems());
        }

        // optionally clear cart if it's a checkout flow - not doing here (business decision)
        return saved;
    }

    // ---- create order from user's active cart ----
    @Override
    @Transactional
    public Order createOrderFromCart(Long userId, Long deliveryAddressId, LocalDate deliveryDate, String paymentMethod, Boolean isOffline) {
        if (userId == null) {
            throw new SecurityException("User must be authenticated to use cart checkout");
        }

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("Your cart is empty"));

        List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getId());
        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Your cart is empty");
        }

        Order order = Order.builder()
                .userId(userId)
                .status("CREATED")
                .deliveryAddressId(deliveryAddressId)
                .deliveryDate(deliveryDate != null ? deliveryDate.atStartOfDay(ZoneOffset.UTC).toInstant() : null)
                .createdAt(Instant.now())
                .items(new ArrayList<>())
                .build();

        double total = 0.0;
        for (CartItem ci : cartItems) {
            Product p = ci.getProduct();
            int qty = ci.getQuantity() == null ? 0 : ci.getQuantity();
            double unitPrice = ci.getUnitPriceSnapshot() == null ? (p.getPrice() == null ? 0.0 : p.getPrice()) : ci.getUnitPriceSnapshot();
            double line = unitPrice * qty;
            total += line;

            OrderItem it = OrderItem.builder()
                    .order(order)
                    .product(p)
                    .productNameSnapshot(p.getName())
                    .vendorSnapshot(p.getVendorName() != null ? p.getVendorName() : p.getVendor())
                    .unitPriceSnapshot(unitPrice)
                    .quantity(qty)
                    .build();

            order.getItems().add(it);
        }

        order.setTotalAmount(total);
        Order saved = orderRepository.save(order);

        // keep cart items (or clear) — business decision. Not automatically deleting.

        return saved;
    }

    // ---- list orders for a user ----
    @Override
    public List<Order> listOrdersForUser(Long userId) {
        if (userId == null) return Collections.emptyList();
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    // ---- get single order for user (only if owner) ----
    @Override
    public Optional<Order> getOrderForUser(Long userId, Long orderId) {
        if (orderId == null) return Optional.empty();
        return orderRepository.findById(orderId)
                .filter(o -> Objects.equals(o.getUserId(), userId));
    }

    // ---- cancel order if allowed ----
    @Override
    @Transactional
    public Order cancelOrder(Long userId, Long orderId) {
        Order o = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));

        // only owner can cancel
        if (!Objects.equals(o.getUserId(), userId)) {
            throw new SecurityException("Not allowed to cancel this order");
        }

        // business rule: only CREATED or PAID can be cancelled (example)
        String st = o.getStatus() == null ? "" : o.getStatus().toUpperCase();
        if (st.equals("CANCELLED")) {
            return o; // already cancelled
        }
        if (!(st.equals("CREATED") || st.equals("PAID") || st.equals("PENDING"))) {
            throw new IllegalStateException("Cannot cancel this order");
        }

        o.setStatus("CANCELLED");
        return orderRepository.save(o);
    }
}


