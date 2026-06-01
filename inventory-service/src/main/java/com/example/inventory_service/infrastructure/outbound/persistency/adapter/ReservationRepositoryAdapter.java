package com.example.inventory_service.infrastructure.outbound.persistency.adapter;

import com.example.inventory_service.domain.model.Reservation;
import com.example.inventory_service.domain.port.out.ReservationRepository;
import com.example.inventory_service.infrastructure.outbound.persistency.entity.ReservationEntity;
import com.example.inventory_service.infrastructure.outbound.persistency.mapper.ReservationMapper;
import com.example.inventory_service.infrastructure.outbound.repository.ReservationJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@AllArgsConstructor
public class ReservationRepositoryAdapter implements ReservationRepository {

    private final ReservationJpaRepository reservationJpaRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public Reservation save(Reservation reservation) {
        ReservationEntity updated = reservationJpaRepository.save(reservationMapper.toEntity(reservation));
        return reservationMapper.toDomain(updated);
    }

    @Override
    public Optional<Reservation> findById(Long id) {
        return reservationJpaRepository.findById(id).map(reservationMapper::toDomain);
    }

    @Override
    public Optional<Reservation> findByOrderId(Long orderId) {
        return reservationJpaRepository.findByOrderId(orderId).map(reservationMapper::toDomain);
    }
}
