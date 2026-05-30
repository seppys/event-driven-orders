package com.example.order_service.infrastructure.outbound.persistence.adapter;

import java.util.List;
import java.util.Optional;

import com.example.order_service.domain.model.Order;
import com.example.order_service.domain.port.out.OrderRepository;
import com.example.order_service.infrastructure.outbound.persistence.entity.OrderEntity;
import com.example.order_service.infrastructure.outbound.persistence.mapper.OrderMapper;
import com.example.order_service.infrastructure.outbound.persistence.repository.OrderJpaRepository;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {

    private final OrderJpaRepository jpaRepository;
    private final OrderMapper orderMapper;

    @Override
    public List<Order> findAll() {
        return jpaRepository.findAll().stream()
            .map(orderMapper::toDomain)
            .toList();
    }

    @Override
    public Optional<Order> findById(Long id) {
        return jpaRepository.findById(id).map(orderMapper::toDomain);
    }

    @Override
    public Order save(Order order) {
        OrderEntity orderEntity = jpaRepository.save(orderMapper.toEntity(order));
        return orderMapper.toDomain(orderEntity);
    }
    
}
