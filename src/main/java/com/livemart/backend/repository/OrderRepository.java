package com.livemart.backend.repository;

import com.livemart.backend.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // list user's orders (descending by creation time)
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);
}


