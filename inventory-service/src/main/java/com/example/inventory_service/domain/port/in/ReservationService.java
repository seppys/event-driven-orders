package com.example.inventory_service.domain.port.in;

import java.util.List;

public interface ReservationService {
    void reserve(ReserveStockCommand command);
    void confirm(Long orderId);
    void markAsFailed(Long orderId);

    record ReserveStockCommand(Long orderId, List<Line> items) {

        public ReserveStockCommand {
            if (orderId == null) {
                throw new IllegalArgumentException("Order id is required");
            }
            if (items == null || items.isEmpty()) {
                throw new IllegalArgumentException("Items is required");
            }
        }

        public record Line(Long productId, int quantity) {
            public Line {
                if (productId == null) {
                    throw new IllegalArgumentException("Product id is required");
                }
                if (quantity <= 0) {
                    throw new IllegalArgumentException("Quantity must be greater than zero");
                }
            }
        }
    }
}
