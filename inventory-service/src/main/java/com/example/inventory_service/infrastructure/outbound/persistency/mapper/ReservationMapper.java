package com.example.inventory_service.infrastructure.outbound.persistency.mapper;

import com.example.inventory_service.domain.model.Reservation;
import com.example.inventory_service.domain.model.ReservationItem;
import com.example.inventory_service.infrastructure.outbound.persistency.entity.ReservationEntity;
import com.example.inventory_service.infrastructure.outbound.persistency.entity.ReservationItemEntity;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ReservationMapper {

    public ReservationEntity toEntity(Reservation reservation) {
        ReservationEntity entity = new ReservationEntity();

        if (reservation.getId() != null) {
            entity.setId(reservation.getId());
        }
        entity.setOrderId(reservation.getOrderId());
        entity.setStatus(reservation.getStatus());

        List<ReservationItemEntity> itemEntities = reservation.getItems().stream()
                .map(item -> toEntity(item, entity))
                .toList();
        entity.setItems(itemEntities);

        return entity;
    }

    private ReservationItemEntity toEntity(ReservationItem item, ReservationEntity parent) {
        ReservationItemEntity entity = new ReservationItemEntity();
        entity.setReservation(parent);
        entity.setProductId(item.getProductId());
        entity.setQuantity(item.getQuantity());
        entity.setUnitPrice(item.getUnitPrice());
        return entity;
    }

    public Reservation toDomain(ReservationEntity entity) {
        List<ReservationItem> items = entity.getItems().stream()
                .map(this::toDomain)
                .toList();

        return new Reservation(
                entity.getId(),
                entity.getOrderId(),
                items,
                entity.getStatus()
        );
    }

    private ReservationItem toDomain(ReservationItemEntity entity) {
        return new ReservationItem(
                entity.getProductId(),
                entity.getQuantity(),
                entity.getUnitPrice()
        );
    }
}