package com.example.api.dto;

import com.example.domain.Order;
import com.example.domain.OrderStatus;

import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        Long userId,
        String productName,
        int quantity,
        OrderStatus status,
        LocalDateTime createdAt
) {

    public static OrderResponse from(final Order order) {
        return new OrderResponse(
                order.getId(),
                order.getUserId(),
                order.getProductName(),
                order.getQuantity(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }
}
