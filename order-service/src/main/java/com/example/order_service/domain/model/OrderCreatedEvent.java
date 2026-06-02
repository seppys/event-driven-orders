package com.example.order_service.domain.model;

import java.time.Instant;
import java.util.List;

public record OrderCreatedEvent(
        String eventId,
        Instant occurredAt,
        Long orderId,
        List<OrderItem> items
) {}
