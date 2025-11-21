package com.livemart.backend.repository;

import com.livemart.backend.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // get all payments linked to an order
    List<Payment> findByOrderId(Long orderId);
}

