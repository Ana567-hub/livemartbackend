package com.livemart.backend.service.impl;

import com.livemart.backend.model.Product;
import com.livemart.backend.repository.ProductRepository;
import com.livemart.backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    @Override
    public List<Product> getAll() {
        return repo.findAll();
    }

    @Override
    public Product getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public List<Product> search(String query) {
        if (query == null || query.isBlank()) {
            return repo.findAll();
        }
        return repo.findByNameContainingIgnoreCase(query);
    }

    @Override
    public Product save(Product product) {
        product.setId(null); // to avoid duplicate PK errors
        return repo.save(product);
    }

    @Override
    public Product update(Long id, Product req) {
        Product p = getById(id);

        p.setName(req.getName());
        p.setCategory(req.getCategory());
        p.setUnit(req.getUnit());
        p.setPrice(req.getPrice());
        p.setStock(req.getStock());
        p.setCaloriesPer100g(req.getCaloriesPer100g());
        p.setDescription(req.getDescription());
        p.setRegion(req.getRegion());
        p.setVendor(req.getVendor());
        p.setVendorName(req.getVendorName());
        p.setProxyAvailable(req.getProxyAvailable());
        p.setAvailableFrom(req.getAvailableFrom());

        return repo.save(p);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}


