package com.livemart.backend.repository;

import com.livemart.backend.model.Product;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCaseAndVendorContainingIgnoreCaseAndRegionContainingIgnoreCase(
            String name, String category, String vendor, String region, Pageable pageable);
}
