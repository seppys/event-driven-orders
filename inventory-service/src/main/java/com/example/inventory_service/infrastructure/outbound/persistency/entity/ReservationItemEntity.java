package com.example.inventory_service.infrastructure.outbound.persistency.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "reservation_items")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ReservationItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private ReservationEntity reservation;

    private Long productId;

    private Integer quantity;

    private BigDecimal unitPrice;
}
