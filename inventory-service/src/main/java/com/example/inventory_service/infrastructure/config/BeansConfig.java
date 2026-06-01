package com.example.inventory_service.infrastructure.config;

import com.example.inventory_service.domain.port.in.ProductService;
import com.example.inventory_service.domain.port.in.ReservationService;
import com.example.inventory_service.domain.port.out.ProductRepository;
import com.example.inventory_service.domain.port.out.ReservationRepository;
import com.example.inventory_service.domain.service.ProductServiceImpl;
import com.example.inventory_service.domain.service.ReservationServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {

    @Bean
    public ProductService productService(ProductRepository productRepository) {
        return new ProductServiceImpl(productRepository);
    }

    @Bean
    public ReservationService reservationService(
            ProductRepository productRepository,
            ReservationRepository reservationRepository
    ) {
        return new ReservationServiceImpl(productRepository, reservationRepository);
    }
}
