package com.example.inventory_service.domain.exception;

public class ReservationNotFoundException extends RuntimeException {

  public ReservationNotFoundException(Long orderId) {
    super("Reservation not found for order with id %d".formatted(orderId));
  }
}