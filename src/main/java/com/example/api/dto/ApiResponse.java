package com.example.api.dto;

public record ApiResponse<T>(
        boolean success,
        T data
) {

    public static <T> ApiResponse<T> ok(final T data) {
        return new ApiResponse<>(true, data);
    }
}
