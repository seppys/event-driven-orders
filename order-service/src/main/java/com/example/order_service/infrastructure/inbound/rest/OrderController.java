package com.example.order_service.infrastructure.inbound.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order_service.domain.model.Order;
import com.example.order_service.domain.model.OrderItem;
import com.example.order_service.domain.port.in.OrderService;
import com.example.order_service.infrastructure.inbound.rest.dto.OrderRequest;
import com.example.order_service.infrastructure.inbound.rest.dto.OrderResponse;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping()
    public ResponseEntity<List<OrderResponse>> getAll() {
        List<OrderResponse> orders = orderService.getAll().stream().map(OrderResponse::from).toList();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getById(@PathVariable Long id) {
        Order order = orderService.getById(id);
        return ResponseEntity.ok(OrderResponse.from(order));
    }

    @PostMapping()
    public ResponseEntity<OrderResponse> create(@RequestBody @Valid OrderRequest orderRequest) {
        List<OrderItem> orderItems = orderRequest.items()
            .stream()
            .map(item -> new OrderItem(
                item.productId(),
                item.quantity(),
                null
            ))
            .toList();
        Order created = orderService.create(orderItems);
        return ResponseEntity.status(HttpStatus.CREATED).body(OrderResponse.from(created));
    }
}
