package com.example.inventory_service.domain.port.out;

import com.example.inventory_service.domain.model.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository {
    void save(Reservation reservation);
    Optional<Reservation> findById(Long id);
}
