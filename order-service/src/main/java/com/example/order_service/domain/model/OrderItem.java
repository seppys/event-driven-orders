package com.example.order_service.domain.model;

import java.math.BigDecimal;

public class OrderItem {
    private Long productId;
    private Integer quantity;
    private BigDecimal unitPrice;

    public OrderItem(Long productId, Integer quantity, BigDecimal unitPrice) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (unitPrice != null && unitPrice.signum() < 0) {
            throw new IllegalArgumentException("UnitPrice cannot be negative");
        }

        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public OrderItem withUnitPrice(BigDecimal unitPrice) {
        return new OrderItem(productId, quantity, unitPrice);
    }

    public Long getProductId() {
        return productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public BigDecimal getTotalPrice() {
        if (unitPrice == null) return null;
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
