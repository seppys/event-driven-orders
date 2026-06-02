package com.example.order_service.domain.port.out;

import com.example.order_service.domain.model.OrderCreatedEvent;
import com.example.order_service.domain.model.OrderFailedEvent;
import com.example.order_service.domain.model.OrderPaidEvent;

public interface OrderEventPublisher {
    void publishCreated(OrderCreatedEvent orderCreatedEvent);
    void publishPaid(OrderPaidEvent orderPaidEvent);
    void publishFailed(OrderFailedEvent orderFailedEvent);
}
