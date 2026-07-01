package com.example.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(
        @NotNull(message = "userId는 필수입니다.")
        Long userId,

        @NotBlank(message = "productName은 필수입니다.")
        String productName,

        @Min(value = 1, message = "quantity는 1 이상이어야 합니다.")
        int quantity
) {
}
