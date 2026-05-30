package com.example.order_service.infrastructure.outbound.persistence.entity;

import java.math.BigDecimal;
import java.util.List;

import com.example.order_service.domain.model.OrderStatus;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderEntity {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @OneToMany(
        mappedBy = "order",
        cascade = CascadeType.ALL,
        fetch = FetchType.LAZY
    )
    private List<OrderItemEntity> items;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
