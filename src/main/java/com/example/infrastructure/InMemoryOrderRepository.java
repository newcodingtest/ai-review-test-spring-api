package com.example.infrastructure;

import com.example.domain.Order;
import com.example.domain.OrderRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryOrderRepository implements OrderRepository {

    private final ConcurrentMap<Long, Order> orders = new ConcurrentHashMap<>();

    @Override
    public Order save(final Order order) {
        orders.put(order.getId(), order);
        return order;
    }

    @Override
    public Optional<Order> findById(final Long orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }

    @Override
    public List<Order> findByUserId(final Long userId) {
        return orders.values()
                .stream()
                .filter(order -> order.getUserId().equals(userId))
                .toList();
    }

    public void clear() {
        orders.clear();
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }
}
