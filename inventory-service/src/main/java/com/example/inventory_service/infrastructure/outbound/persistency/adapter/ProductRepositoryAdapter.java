package com.example.inventory_service.infrastructure.outbound.persistency.adapter;

import com.example.inventory_service.domain.model.Product;
import com.example.inventory_service.domain.port.out.ProductRepository;
import com.example.inventory_service.infrastructure.outbound.persistency.entity.ProductEntity;
import com.example.inventory_service.infrastructure.outbound.persistency.mapper.ProductMapper;
import com.example.inventory_service.infrastructure.outbound.repository.ProductJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class ProductRepositoryAdapter implements ProductRepository {

    private final ProductJpaRepository jpaRepository;
    private final ProductMapper productMapper;

    @Override
    public Product save(Product product) {
        ProductEntity newProduct = jpaRepository.save(productMapper.toEntity(product));
        return productMapper.toDomain(newProduct);
    }

    @Override
    public Optional<Product> findById(Long productId) {
        return jpaRepository.findById(productId).map(productMapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(productMapper::toDomain)
                .toList();
    }

    @Override
    public List<Product> findAllById(List<Long> productIds) {
        return jpaRepository.findAllById(productIds)
                .stream()
                .map(productMapper::toDomain)
                .toList();
    }

    @Override
    public void delete(Long productId) {
        jpaRepository.deleteById(productId);
    }
}
