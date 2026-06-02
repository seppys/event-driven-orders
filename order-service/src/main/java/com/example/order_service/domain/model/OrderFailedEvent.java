package com.example.order_service.domain.model;

import java.time.Instant;

public record OrderFailedEvent(
        String eventId,
        Instant occurredAt,
        Long orderId
//        List<OrderItem> items
) {}
