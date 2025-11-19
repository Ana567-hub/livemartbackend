package com.livemart.backend.repository;

import com.livemart.backend.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);
    Optional<Order> findByIdAndUserId(Long id, Long userId);

   /* @Query("""
    SELECT DISTINCT o
    FROM Order o
    JOIN o.items i
    JOIN i.product p
    WHERE LOWER(p.vendor) = LOWER(:vendor)
""")
    List<Order> findOrdersByVendor(String vendor);*/
}

