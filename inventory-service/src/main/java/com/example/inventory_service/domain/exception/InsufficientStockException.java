package com.example.inventory_service.domain.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }

    public InsufficientStockException(Long productId, Integer quantity, Integer stock) {
        super("Insufficient stock for product with id %d: requested %d, available %d"
                .formatted(productId, quantity, stock));
    }
}
