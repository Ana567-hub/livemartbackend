package com.livemart.backend.controller;

import com.livemart.backend.dto.ProductDto;
import com.livemart.backend.dto.ProductUpdateRequest;
import com.livemart.backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @GetMapping("/products")
    public Page<ProductDto> list(
            @RequestParam(required=false) String category,
            @RequestParam(required=false) String region,
            @RequestParam(required=false) String vendor,
            @RequestParam(name="query", required=false) String query,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="20") int limit) {
        return service.list(category, region, vendor, query, page, limit);
    }

    @GetMapping("/products/{id}")
    public ProductDto get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping("/products/search")
    public Page<ProductDto> search(
            @RequestParam(name="q", required=false) String q,
            @RequestParam(required=false) String region,
            @RequestParam(required=false) String category,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="20") int limit) {
        return service.list(category, region, null, q, page, limit);
    }

    @PutMapping("/products/{id}")
    public ProductDto updateProduct(
            @PathVariable Long id,
            @RequestBody ProductUpdateRequest req) {
        return service.update(id, req.getPrice(), req.getStock());
    }
}


