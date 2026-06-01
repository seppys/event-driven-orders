package com.example.inventory_service.domain.service;

import com.example.inventory_service.domain.exception.InsufficientStockException;
import com.example.inventory_service.domain.exception.ProductNotFoundException;
import com.example.inventory_service.domain.exception.ReservationNotFoundException;
import com.example.inventory_service.domain.model.Product;
import com.example.inventory_service.domain.model.Reservation;
import com.example.inventory_service.domain.model.ReservationItem;
import com.example.inventory_service.domain.port.in.InventoryService;
import com.example.inventory_service.domain.port.out.ProductRepository;
import com.example.inventory_service.domain.port.out.ReservationRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productRepository;
    private final ReservationRepository reservationRepository;

    public InventoryServiceImpl(ProductRepository productRepository, ReservationRepository reservationRepository) {
        this.productRepository = productRepository;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public void reserve(ReserveStockCommand command) {
        List<Long> ids = command.items().stream()
            .map(ReserveStockCommand.Line::productId)
            .sorted()
            .toList();

        Map<Long, Product> products = productRepository.findAllById(ids)
                .stream()
                .collect(Collectors.toMap(Product::getId, p -> p));

        for (var item : command.items()) {
            Product p = products.get(item.productId());
            if (p == null) throw new ProductNotFoundException("Product not found with id " + item.productId());
            if (p.getStock() < item.quantity()) {
                throw new InsufficientStockException(p.getId(), p.getStock(), item.quantity());
            }
        }

        for (var item : command.items().stream().sorted(Comparator.comparing(ReserveStockCommand.Line::productId)).toList()) {
            Product p = products.get(item.productId());
            p.decreaseStock(item.quantity());
            productRepository.save(p);
        }
    }

    @Override
    public void confirm(Long orderId) {
        Reservation reservation = reservationRepository.findById(orderId).orElseThrow(() -> new ReservationNotFoundException(orderId));
        reservation.markAsConfirmed();
        reservationRepository.save(reservation);
    }

    @Override
    public void markAsFailed(Long orderId) {
        Reservation reservation = reservationRepository.findById(orderId).orElseThrow(() -> new ReservationNotFoundException(orderId));
        reservation.markAsFailed();
        reservationRepository.save(reservation);
    }
}
