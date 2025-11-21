package com.livemart.backend.service;

import com.livemart.backend.model.Product;

import java.util.List;

public interface ProductService {

    List<Product> getAll();

    Product getById(Long id);

    List<Product> search(String query);

    Product save(Product product);

    Product update(Long id, Product product);

    void delete(Long id);
}


