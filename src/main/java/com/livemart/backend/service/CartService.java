package com.livemart.backend.service;

import com.livemart.backend.dto.CartDto;
import com.livemart.backend.dto.CartItemCreateRequest;
import com.livemart.backend.dto.CartItemDto;
import com.livemart.backend.dto.CartItemUpdateRequest;
import com.livemart.backend.model.Cart;
import com.livemart.backend.model.CartItem;
import com.livemart.backend.model.Product;
import com.livemart.backend.repository.CartItemRepository;
import com.livemart.backend.repository.CartRepository;
import com.livemart.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository carts;
    private final CartItemRepository items;
    private final ProductRepository products;

    /** Must be writeable because it may INSERT a new cart row */
    @Transactional
    private Cart getOrCreateCart(Long userId) {
        return carts.findByUserId(userId).orElseGet(() -> {
            Cart c = Cart.builder()
                    .userId(userId)
                    .createdAt(Instant.now())
                    .build();
            return carts.save(c);
        });
    }

    /** View now writeable so first call can create the cart */
    @Transactional
    public CartDto view(Long userId) {
        Cart cart = getOrCreateCart(userId);
        return toDTO(cart);
    }

    @Transactional
    public CartDto addItem(Long userId, Long productId, Integer qty) {
        if (qty == null || qty <= 0) throw new IllegalArgumentException("qty must be > 0");
        Cart cart = getOrCreateCart(userId);
        Product p = products.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("product not found"));

        // If same product already in cart, just bump qty
        Optional<CartItem> existing = cart.getItems().stream()
                .filter(ci -> ci.getProduct().getId().equals(productId))
                .findFirst();

        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + qty);
        } else {
            CartItem ci = CartItem.builder()
                    .cart(cart)
                    .product(p)
                    .quantity(qty)
                    .unitPriceSnapshot(p.getPrice())
                    .build();
            cart.getItems().add(ci);
        }
        Cart saved = carts.save(cart);
        return toDTO(saved);
    }

    @Transactional
    public CartDto updateQty(Long userId, Long cartItemId, Integer qty) {
        if (qty == null || qty < 0) throw new IllegalArgumentException("qty must be >= 0");
        Cart cart = getOrCreateCart(userId);
        CartItem ci = items.findById(cartItemId)
                .orElseThrow(() -> new IllegalArgumentException("cart item not found"));
        if (!ci.getCart().getId().equals(cart.getId())) {
            throw new IllegalArgumentException("item does not belong to user's cart");
        }

        if (qty == 0) {
            cart.getItems().remove(ci);
            items.delete(ci);
        } else {
            ci.setQuantity(qty);
        }
        Cart saved = carts.save(cart);
        return toDTO(saved);
    }

    @Transactional
    public CartDto deleteItem(Long userId, Long cartItemId) {
        Cart cart = getOrCreateCart(userId);
        CartItem ci = items.findById(cartItemId)
                .orElseThrow(() -> new IllegalArgumentException("cart item not found"));
        if (!ci.getCart().getId().equals(cart.getId())) {
            throw new IllegalArgumentException("item does not belong to user's cart");
        }
        cart.getItems().remove(ci);
        items.delete(ci);
        Cart saved = carts.save(cart);
        return toDTO(saved);
    }

    private CartDto toDTO(Cart cart) {
        List<CartItemDto> list = cart.getItems().stream().map(ci -> {
            double unit = ci.getUnitPriceSnapshot();
            int q = ci.getQuantity();
            double line = unit * q;

            return CartItemDto.builder()
                    .cart_item_id(ci.getId())
                    .product_id(ci.getProduct().getId())
                    .name(ci.getProduct().getName())
                    .unit_price(unit)
                    .qty(q)
                    .line_total(line)
                    .vendor(ci.getProduct().getVendor())
                    .build();
        }).collect(Collectors.toList());

        double subtotal = list.stream().mapToDouble(CartItemDto::getLine_total).sum();

        Map<String, Double> vendorSplit = list.stream()
                .collect(Collectors.groupingBy(
                        i -> i.getVendor() == null ? "Unknown" : i.getVendor(),
                        Collectors.summingDouble(CartItemDto::getLine_total)
                ));

        return CartDto.builder()
                .items(list)
                .subtotal(subtotal)
                .vendor_split(vendorSplit)
                .savings(null)
                .build();
    }
}


