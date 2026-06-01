package com.example.inventory_service.infrastructure.outbound.repository;

import com.example.inventory_service.infrastructure.outbound.persistency.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReservationJpaRepository extends JpaRepository<ReservationEntity, Long> {
    Optional<ReservationEntity> findByOrderId(Long orderId);
}
