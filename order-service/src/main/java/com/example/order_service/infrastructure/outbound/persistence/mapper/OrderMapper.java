package com.example.order_service.infrastructure.outbound.persistence.mapper;

import org.springframework.stereotype.Component;

import com.example.order_service.domain.model.Order;
import com.example.order_service.domain.model.OrderItem;
import com.example.order_service.infrastructure.outbound.persistence.entity.OrderEntity;
import com.example.order_service.infrastructure.outbound.persistence.entity.OrderItemEntity;

@Component
public class OrderMapper {

    public OrderEntity toEntity(Order order) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setId(order.getId());
        orderEntity.setAmount(order.getAmount());
        orderEntity.setStatus(order.getStatus());
        orderEntity.setItems(order.getItems().stream().map(item -> toEntity(item, orderEntity)).toList());
        return orderEntity;
    }

    public Order toDomain(OrderEntity orderEntity) {
        return new Order(
            orderEntity.getId(),
            orderEntity.getItems().stream().map(item -> toDomain(item)).toList(),
            orderEntity.getAmount(),
            orderEntity.getStatus()
        );
    }

    private OrderItemEntity toEntity(OrderItem orderItem, OrderEntity orderEntity) {
        OrderItemEntity orderItemEntity = new OrderItemEntity();
        orderItemEntity.setProductId(orderItem.getProductId());
        orderItemEntity.setOrder(orderEntity);
        orderItemEntity.setProductId(orderItem.getProductId());
        orderItemEntity.setQuantity(orderItem.getQuantity());
        orderItemEntity.setUnitPrice(orderItem.getUnitPrice());

        return orderItemEntity;
    }

    private OrderItem toDomain(OrderItemEntity orderItemEntity) {
        return new OrderItem(
            orderItemEntity.getProductId(), 
            orderItemEntity.getQuantity(), 
            orderItemEntity.getUnitPrice()
        );
    }
}
