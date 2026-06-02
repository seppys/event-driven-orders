package com.example.order_service.infrastructure.config;

import com.example.order_service.domain.port.in.OrderService;
import com.example.order_service.domain.port.out.OrderEventPublisher;
import com.example.order_service.domain.port.out.OrderRepository;
import com.example.order_service.domain.service.OrderServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {

    @Bean
    public OrderService orderService(OrderRepository orderRepository, OrderEventPublisher orderEventPublisher) {
        return new OrderServiceImpl(orderRepository,  orderEventPublisher);
    }
}