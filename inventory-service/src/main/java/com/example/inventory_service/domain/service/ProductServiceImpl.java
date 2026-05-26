package com.example.inventory_service.domain.service;

import com.example.inventory_service.domain.exception.ProductNotFoundException;
import com.example.inventory_service.domain.model.Product;
import com.example.inventory_service.domain.port.in.ProductService;
import com.example.inventory_service.domain.port.out.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Product create(String name, String description, BigDecimal price, int initialStock) {
        Product product = Product.create(name, description, price, initialStock);
        return repository.save(product);
    }

    @Override
    public Optional<Product> findById(Long productId) {
        return repository.findById(productId);
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Override
    public void restock(Long productId, int quantity) {
        Product product = repository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product with id %d not found".formatted(productId)));
        product.increaseStock(quantity);
        repository.save(product);
    }

    @Override
    public void delete(Long productId) {
        Product product = repository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product with id %d not found".formatted(productId)));
        repository.save(product);
    }
}