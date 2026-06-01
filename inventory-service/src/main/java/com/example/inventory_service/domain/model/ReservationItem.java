package com.example.inventory_service.domain.model;

import java.math.BigDecimal;

public class ReservationItem {
    private Long productId;
    private Integer quantity;
    private BigDecimal unitPrice;

    public ReservationItem(Long productId, Integer quantity, BigDecimal unitPrice) {
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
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
}
