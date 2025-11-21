package com.livemart.backend.repository;

import com.livemart.backend.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // fetch all items in a cart
    List<CartItem> findByCartId(Long cartId);
}


