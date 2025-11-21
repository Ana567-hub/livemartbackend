package com.livemart.backend.controller;

import com.livemart.backend.model.Product;
import com.livemart.backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    // -------------------------------------
    // GET ALL PRODUCTS
    // -------------------------------------
    @GetMapping("/products")
    public ResponseEntity<?> listProducts(
            @RequestParam(required = false) String query
    ) {
        if (query != null && !query.isBlank()) {
            return ResponseEntity.ok(service.search(query));
        }
        return ResponseEntity.ok(service.getAll());
    }

    // -------------------------------------
    // GET PRODUCT BY ID
    // -------------------------------------
    @GetMapping("/products/{id}")
    public ResponseEntity<?> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // -------------------------------------
    // CREATE PRODUCT
    // -------------------------------------
    @PostMapping("/products")
    public ResponseEntity<?> createProduct(@RequestBody Product p) {
        Product saved = service.save(p);
        return ResponseEntity.ok(saved);
    }

    // -------------------------------------
    // UPDATE PRODUCT
    // -------------------------------------
    @PutMapping("/products/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @RequestBody Product req
    ) {
        Product updated = service.update(id, req);
        return ResponseEntity.ok(updated);
    }

    // -------------------------------------
    // DELETE PRODUCT
    // -------------------------------------
    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(Map.of("message", "Product deleted"));
    }
}



