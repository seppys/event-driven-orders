package com.example.order_service.domain.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.example.order_service.domain.exception.OrderNotFoundException;
import com.example.order_service.domain.model.*;
import com.example.order_service.domain.port.in.OrderService;
import com.example.order_service.domain.port.out.OrderEventPublisher;
import com.example.order_service.domain.port.out.OrderRepository;

public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;
    private final OrderEventPublisher orderEventPublisher;

    public OrderServiceImpl(OrderRepository orderRepository,  OrderEventPublisher orderEventPublisher) {
        this.orderRepository = orderRepository;
        this.orderEventPublisher = orderEventPublisher;
    }

    @Override
    public Order create(List<OrderItem> items) {
        Order order = Order.create(items);
        Order saved = orderRepository.save(order);

        orderEventPublisher.publishCreated(new OrderCreatedEvent(
            UUID.randomUUID().toString(),
            Instant.now(),
            saved.getId(),
            saved.getItems())
        );

        return saved;
    }

    @Override
    public Order getById(Long orderId) {
        return orderRepository.findById(orderId).orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    @Override
    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    @Override
    public void markAsPaid(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new OrderNotFoundException(orderId));
        order.markAsPaid();
        orderRepository.save(order);

        orderEventPublisher.publishPaid(new OrderPaidEvent(
            UUID.randomUUID().toString(),
            Instant.now(),
            order.getId())
        );
    }

    @Override
    public void maskAsFailed(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new OrderNotFoundException(orderId));
        order.maskAsFailed();
        orderRepository.save(order);

        orderEventPublisher.publishFailed(new OrderFailedEvent(
                UUID.randomUUID().toString(),
                Instant.now(),
                order.getId())
        );
    }
}
