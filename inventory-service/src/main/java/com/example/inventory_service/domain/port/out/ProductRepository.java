package com.example.inventory_service.domain.port.out;

import com.example.inventory_service.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(Long productId);
    List<Product> findAll();
    List<Product> findAllById(List<Long> productIds);
    void delete(Long productId);
}
