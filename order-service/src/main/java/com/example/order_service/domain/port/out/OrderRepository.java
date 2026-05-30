package com.example.order_service.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.example.order_service.domain.model.Order;

public interface OrderRepository {
    List<Order> findAll();
    Optional<Order> findById(Long id);
    Order save(Order order);
}
