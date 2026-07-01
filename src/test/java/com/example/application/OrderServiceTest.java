package com.example.application;

import com.example.common.exception.InvalidOrderStateException;
import com.example.common.exception.OrderNotFoundException;
import com.example.domain.Order;
import com.example.domain.OrderStatus;
import com.example.infrastructure.InMemoryOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class OrderServiceTest {

    private InMemoryOrderRepository orderRepository;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderRepository = new InMemoryOrderRepository();
        orderService = new OrderService(orderRepository);
    }

    @Test
    void createOrder_shouldCreateOrder() {
        Order order = orderService.createOrder(1L, "keyboard", 2);

        assertThat(order.getId()).isNotNull();
        assertThat(order.getUserId()).isEqualTo(1L);
        assertThat(order.getProductName()).isEqualTo("keyboard");
        assertThat(order.getQuantity()).isEqualTo(2);
        assertThat(order.getStatus()).isEqualTo(OrderStatus.CREATED);
    }

    @Test
    void getOrder_shouldThrowException_whenOrderDoesNotExist() {
        assertThatThrownBy(() -> orderService.getOrder(999L))
                .isInstanceOf(OrderNotFoundException.class);
    }

    @Test
    void cancelOrder_shouldCancelCreatedOrder() {
        Order order = orderService.createOrder(1L, "mouse", 1);

        Order canceledOrder = orderService.cancelOrder(order.getId());

        assertThat(canceledOrder.getStatus()).isEqualTo(OrderStatus.CANCELED);
        assertThat(canceledOrder.isCanceled()).isTrue();
    }

    @Test
    void cancelOrder_shouldThrowException_whenOrderAlreadyCanceled() {
        Order order = orderService.createOrder(1L, "monitor", 1);
        orderService.cancelOrder(order.getId());

        assertThatThrownBy(() -> orderService.cancelOrder(order.getId()))
                .isInstanceOf(InvalidOrderStateException.class);
    }

    @Test
    void getUserOrders_shouldReturnOnlyUserOrders() {
        orderService.createOrder(1L, "keyboard", 1);
        orderService.createOrder(1L, "mouse", 1);
        orderService.createOrder(2L, "monitor", 1);

        assertThat(orderService.getUserOrders(1L)).hasSize(2);
        assertThat(orderService.getUserOrders(2L)).hasSize(1);
    }
}
