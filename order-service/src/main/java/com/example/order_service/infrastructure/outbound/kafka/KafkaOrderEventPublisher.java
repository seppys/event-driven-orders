package com.example.order_service.infrastructure.outbound.kafka;

import com.example.order_service.domain.model.OrderCreatedEvent;
import com.example.order_service.domain.model.OrderFailedEvent;
import com.example.order_service.domain.model.OrderPaidEvent;
import com.example.order_service.domain.port.out.OrderEventPublisher;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaOrderEventPublisher implements OrderEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaOrderEventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishCreated(OrderCreatedEvent orderCreatedEvent) {
        kafkaTemplate.send(
                KafkaTopics.ORDER_CREATED,
                String.valueOf(orderCreatedEvent.orderId()),
                orderCreatedEvent
        );
    }

    @Override
    public void publishPaid(OrderPaidEvent orderPaidEvent) {
        kafkaTemplate.send(
                KafkaTopics.ORDER_PAID,
                String.valueOf(orderPaidEvent.orderId()),
                orderPaidEvent
        );
    }

    @Override
    public void publishFailed(OrderFailedEvent orderFailedEvent) {
        kafkaTemplate.send(
                KafkaTopics.ORDER_FAILED,
                String.valueOf(orderFailedEvent.orderId()),
                orderFailedEvent
        );
    }
}
