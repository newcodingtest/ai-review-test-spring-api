package com.example.common;

public record ErrorResponse(
        boolean success,
        String code,
        String message
) {

    public static ErrorResponse of(
            final String code,
            final String message
    ) {
        return new ErrorResponse(false, code, message);
    }
}
