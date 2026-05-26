package com.example.inventory_service.domain.model;

import com.example.inventory_service.domain.exception.InvalidReservationStateException;

import java.util.List;

public class Reservation {
    private Long id;
    private List<ReservationItem> items;
    private ReservationStatus status;

    public Long getId() {
        return id;
    }

    public List<ReservationItem> getItems() {
        return items;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void changeStatus(ReservationStatus status) {
        if (status == ReservationStatus.PENDING) {
            throw new InvalidReservationStateException("Cannot change status to PENDING");
        }
        if (status == ReservationStatus.CONFIRMED && this.status != ReservationStatus.PENDING) {
            throw new InvalidReservationStateException("Cannot change status to CONFIRMED, current status: %s".formatted(this.status.name()));
        }
        if (status == ReservationStatus.COMPLETED &&  this.status == ReservationStatus.CONFIRMED) {
            throw new InvalidReservationStateException("Cannot change status to COMPLETED, current status: %s".formatted(this.status.name()));
        }

        this.status = status;
    }
}
