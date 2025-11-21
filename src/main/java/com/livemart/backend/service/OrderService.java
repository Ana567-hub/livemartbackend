package com.livemart.backend.service;

import com.livemart.backend.dto.OrderCreateRequest;
import com.livemart.backend.model.Order;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OrderService {

    Order createOrderFromItems(Long userId, OrderCreateRequest request);

    Order createOrderFromCart(Long userId, Long deliveryAddressId, LocalDate deliveryDate, String paymentMethod, Boolean isOffline);

    List<Order> listOrdersForUser(Long userId);

    Optional<Order> getOrderForUser(Long userId, Long orderId);

    Order cancelOrder(Long userId, Long orderId);
}


