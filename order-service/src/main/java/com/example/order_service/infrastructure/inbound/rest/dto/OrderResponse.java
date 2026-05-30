package com.example.order_service.infrastructure.inbound.rest.dto;

import java.math.BigDecimal;
import java.util.List;

import com.example.order_service.domain.model.Order;
import com.example.order_service.domain.model.OrderItem;
import com.example.order_service.domain.model.OrderStatus;

public record OrderResponse(
    Long id,
    List<OrderItemResponse> items,
    OrderStatus status,
    BigDecimal amount
) {
    public record OrderItemResponse(
        Long productId,
        Integer quantity,
        BigDecimal unitPrice
    ) {
        public static OrderItemResponse from(OrderItem orderItem) {
            return new OrderItemResponse(
                orderItem.getProductId(),
                orderItem.getQuantity(),
                orderItem.getUnitPrice()
            );
        }
    }

    public static OrderResponse from(Order order) {
        return new OrderResponse(
            order.getId(), 
            order.getItems().stream().map(OrderItemResponse::from).toList(), 
            order.getStatus(), 
            order.getAmount()
        );
    }
}
