package com.example.order_service.infrastructure.inbound.rest.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;

public record OrderRequest(
    List<OrderItemRequest> items
) {
    public record OrderItemRequest(
        @NotNull(message = "Product id is required")
        Long productId,

        @NotNull(message = "Quantity is required")
        Integer quantity
    ) {   
    }
}
