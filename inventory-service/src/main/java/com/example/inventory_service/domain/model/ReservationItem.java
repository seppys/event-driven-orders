package com.example.inventory_service.domain.model;

public class ReservationItem {
    private Long productId;
    private Long quantity;
    private float unitPrice;

    public ReservationItem(Long productId, Long quantity, float unitPrice) {
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Long getProductId() {
        return productId;
    }

    public Long getQuantity() {
        return quantity;
    }

    public float getUnitPrice() {
        return unitPrice;
    }
}
