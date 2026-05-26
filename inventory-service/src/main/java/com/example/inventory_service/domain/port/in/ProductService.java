package com.example.inventory_service.domain.port.in;

import com.example.inventory_service.domain.model.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product create(String name, String description, BigDecimal price, int initialStock);
    Optional<Product> findById(Long id);
    List<Product> findAll();
    void restock(Long productId, int quantity);
    void delete(Long productId);
}
