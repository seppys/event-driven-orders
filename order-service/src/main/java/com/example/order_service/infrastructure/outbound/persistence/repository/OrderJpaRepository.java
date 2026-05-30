package com.example.order_service.infrastructure.outbound.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.order_service.infrastructure.outbound.persistence.entity.OrderEntity;

public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long> {
    @EntityGraph(attributePaths = {"items"})
    Optional<OrderEntity> findById(Long id);
}
