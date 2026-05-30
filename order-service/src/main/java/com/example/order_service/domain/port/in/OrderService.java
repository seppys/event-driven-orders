package com.example.order_service.domain.port.in;

import java.util.List;

import com.example.order_service.domain.model.Order;
import com.example.order_service.domain.model.OrderItem;

public interface OrderService {
    Order create(List<OrderItem> items);
    Order getById(Long orderId);
    List<Order> getAll();
    void markAsPaid(Long orderId);
    void maskAsFailed(Long orderId);
}
