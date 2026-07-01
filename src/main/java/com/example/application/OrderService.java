package com.example.application;

import com.example.common.exception.OrderNotFoundException;
import com.example.domain.Order;
import com.example.domain.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final AtomicLong idGenerator = new AtomicLong(1L);

    public OrderService(final OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(
            final Long userId,
            final String productName,
            final int quantity
    ) {
        Long orderId = idGenerator.getAndIncrement();

        Order order = Order.create(
                orderId,
                userId,
                productName,
                quantity
        );

        return orderRepository.save(order);
    }

    public Order getOrder(final Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    public Order cancelOrder(final Long orderId) {
        Order order = getOrder(orderId);
        order.cancel();

        return orderRepository.save(order);
    }

    public List<Order> getUserOrders(final Long userId) {
        return orderRepository.findByUserId(userId);
    }
}
