package com.example.inventory_service.domain.model;

import com.example.inventory_service.domain.exception.InvalidReservationStateException;

import java.util.List;

public class Reservation {
    private Long id;
    private Long orderId;
    private List<ReservationItem> items;
    private ReservationStatus status;

    public Reservation(Long id, Long orderId, List<ReservationItem> items, ReservationStatus status) {
        this.id = id;
        this.orderId = orderId;
        this.items = items;
        this.status = status;
    }

    public static Reservation create(Long orderId, List<ReservationItem> items) {
        return new Reservation(null, orderId, items, ReservationStatus.PENDING);
    }

    public Long getId() {
        return id;
    }

    public Long getOrderId() {
        return orderId;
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
        if (status == ReservationStatus.FAILED &&  this.status == ReservationStatus.CONFIRMED) {
            throw new InvalidReservationStateException("Cannot change status to FAILED, current status: %s".formatted(this.status.name()));
        }

        this.status = status;
    }

    public void markAsConfirmed() {
        if (this.status != ReservationStatus.PENDING) {
            throw new InvalidReservationStateException("Cannot change status to CONFIRMED, current status: %s".formatted(this.status.name()));
        }

        this.status = ReservationStatus.CONFIRMED;
    }

    public void markAsFailed() {
        if (this.status != ReservationStatus.PENDING) {
            throw new InvalidReservationStateException("Cannot change status to FAILED, current status: %s".formatted(this.status.name()));
        }

        this.status = ReservationStatus.FAILED;
    }
}
