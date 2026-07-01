package com.example.domain;

import com.example.common.exception.InvalidOrderStateException;

import java.time.LocalDateTime;
import java.util.Objects;

public class Order {

    private final Long id;
    private final Long userId;
    private final String productName;
    private final int quantity;
    private OrderStatus status;
    private final LocalDateTime createdAt;

    private Order(
            final Long id,
            final Long userId,
            final String productName,
            final int quantity,
            final OrderStatus status,
            final LocalDateTime createdAt
    ) {
        this.id = Objects.requireNonNull(id);
        this.userId = Objects.requireNonNull(userId);
        this.productName = Objects.requireNonNull(productName);
        this.quantity = quantity;
        this.status = Objects.requireNonNull(status);
        this.createdAt = Objects.requireNonNull(createdAt);

        validateQuantity(quantity);
    }

    public static Order create(
            final Long id,
            final Long userId,
            final String productName,
            final int quantity
    ) {
        return new Order(
                id,
                userId,
                productName,
                quantity,
                OrderStatus.CREATED,
                LocalDateTime.now()
        );
    }

    public void cancel() {
        if (status == OrderStatus.CANCELED) {
            throw new InvalidOrderStateException("이미 취소된 주문입니다.");
        }

        this.status = OrderStatus.CANCELED;
    }

    public boolean isCanceled() {
        return status == OrderStatus.CANCELED;
    }

    private void validateQuantity(final int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("주문 수량은 1개 이상이어야 합니다.");
        }
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}