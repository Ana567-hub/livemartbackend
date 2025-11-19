package com.livemart.backend.service;

import com.livemart.backend.dto.ProductDto;
import com.livemart.backend.model.Product;
import com.livemart.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repo;

    public Page<ProductDto> list(String category, String region, String vendor, String query, int page, int limit) {
        String q = query == null ? "" : query;
        String c = category == null ? "" : category;
        String r = region == null ? "" : region;
        String v = vendor == null ? "" : vendor;

        Pageable pageable = PageRequest.of(
                Math.max(page, 0),
                Math.max(limit, 1),
                Sort.by("id").descending()
        );

        return repo.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCaseAndVendorContainingIgnoreCaseAndRegionContainingIgnoreCase(
                q, c, v, r, pageable
        ).map(this::toDTO);
    }

    public ProductDto get(Long id) {
        return repo.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }

    private ProductDto toDTO(Product m) {
        return ProductDto.builder()
                .id(m.getId())
                .name(m.getName())
                .category(m.getCategory())
                .unit(m.getUnit())
                .price(m.getPrice())
                .region(m.getRegion())
                .vendor(m.getVendor())
                .stock(m.getStock())
                .description(m.getDescription())
                .build();
    }

    // ---------------------------
    // FIXED UPDATE ENDPOINT LOGIC
    // ---------------------------
    @Transactional
    public ProductDto update(Long id, Double price, Integer stock) {

        Product p = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        if (price != null) p.setPrice(price);
        if (stock != null) p.setStock(stock);

        repo.save(p);

        return toDTO(p);
    }
}


