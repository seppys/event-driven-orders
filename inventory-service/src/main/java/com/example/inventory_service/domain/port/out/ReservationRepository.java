package com.example.inventory_service.domain.port.out;

import com.example.inventory_service.domain.model.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository {
    Reservation save(Reservation reservation);
    Optional<Reservation> findById(Long id);
    Optional<Reservation> findByOrderId(Long orderId);
}
