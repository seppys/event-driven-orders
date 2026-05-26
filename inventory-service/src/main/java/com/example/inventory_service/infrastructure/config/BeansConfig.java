package com.example.inventory_service.infrastructure.config;

import com.example.inventory_service.domain.port.in.ProductService;
import com.example.inventory_service.domain.port.out.ProductRepository;
import com.example.inventory_service.domain.service.ProductServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {

    @Bean
    public ProductService productService(ProductRepository productRepository) {
        return new ProductServiceImpl(productRepository);
    }
}
