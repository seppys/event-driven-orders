package com.example.inventory_service.infrastructure.outbound.repository;

import com.example.inventory_service.infrastructure.outbound.persistency.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {
}
