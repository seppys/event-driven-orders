package com.example.inventory_service.domain.model;

import com.example.inventory_service.domain.exception.InsufficientStockException;

import java.math.BigDecimal;

public class Product {
    private Long id;
    private String name;
    private String description;
    private BigDecimal   price;
    private int stock;

    public Product(Long id, String name, String description, BigDecimal price, int stock) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    public static Product create(String name, String description, BigDecimal price, int stock) {
        return new Product(null, name, description, price, stock);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void increaseStock(int n) {
        stock += n;
    }

    public void decreaseStock(int n) {
        if (n <= 0) {
            throw  new IllegalArgumentException("Quantity must be greater than zero");
        }
        if (stock < n) {
            throw new InsufficientStockException("Insufficient stock for product %s: available=%d, requested:%d".formatted(id, stock, n));
        }

        stock -= n;
    }

    public void changePrice(float price) {
        if (price <= 0) {
            throw  new IllegalArgumentException("Price must be greater than zero");
        }

        price = price;
    }
}
