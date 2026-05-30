package com.example.order_service.domain.model;

import java.math.BigDecimal;
import java.util.List;

public class Order {
    private Long id;
    private List<OrderItem> items;
    private BigDecimal amount;
    private OrderStatus status;

    public Order(Long id, List<OrderItem> items, BigDecimal amount,  OrderStatus status) {
        this.id = id;
        this.items = List.copyOf(items);
        this.amount = amount;
        this.status = status;
    }

    public static Order create(List<OrderItem> items) {
        return new Order(null, items, null, OrderStatus.CREATED);   // amount null
    }

    public Long getId() {
        return id;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void markAsPaid() {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException("The order should be in CREATED status, current status: %s".formatted(status.toString()));
        }

        status = OrderStatus.PAID;
    }

    public void maskAsFailed() {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException("The order should be in CREATED status, current status: %s".formatted(status.toString()));
        }

        status = OrderStatus.FAILED;
    }
}
