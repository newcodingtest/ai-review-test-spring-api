package com.example.api;

import com.example.api.dto.ApiResponse;
import com.example.api.dto.CreateOrderRequest;
import com.example.api.dto.OrderResponse;
import com.example.application.OrderService;
import com.example.domain.Order;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(final OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ApiResponse<OrderResponse> createOrder(
            @Valid @RequestBody final CreateOrderRequest request
    ) {
        Order order = orderService.createOrder(
                request.userId(),
                request.productName(),
                request.quantity()
        );

        return ApiResponse.ok(OrderResponse.from(order));
    }

    @GetMapping("/{orderId}")
    public ApiResponse<OrderResponse> getOrder(
            @PathVariable final Long orderId
    ) {
        Order order = orderService.getOrder(orderId);

        return ApiResponse.ok(OrderResponse.from(order));
    }

    @PostMapping("/{orderId}/cancel")
    public ApiResponse<OrderResponse> cancelOrder(
            @PathVariable final Long orderId
    ) {
        Order order = orderService.cancelOrder(orderId);

        return ApiResponse.ok(OrderResponse.from(order));
    }

    @GetMapping
    public ApiResponse<List<OrderResponse>> getUserOrders(
            @RequestParam final Long userId
    ) {
        List<OrderResponse> orders = orderService.getUserOrders(userId)
                .stream()
                .map(OrderResponse::from)
                .toList();

        return ApiResponse.ok(orders);
    }
}
