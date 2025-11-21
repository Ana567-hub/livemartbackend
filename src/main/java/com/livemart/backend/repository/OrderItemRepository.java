package com.livemart.backend.repository;

import com.livemart.backend.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // fetch all items under one order
    List<OrderItem> findByOrderId(Long orderId);
}


