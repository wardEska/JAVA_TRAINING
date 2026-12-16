package com.lev2.common.dto;

import org.springframework.http.HttpStatus;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;



public record ApiResponse<T>(
        int status,
        String message,
        T data
) {

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(
                HttpStatus.OK.value(),
                "Success",
                data
        );
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(
                HttpStatus.OK.value(),
                message,
                null
        );
    }

    public static <T> ApiResponse<T> noContent() {
        return new ApiResponse<>(
                HttpStatus.NO_CONTENT.value(),
                null,
                null
        );
    }

    public static <T> ApiResponse<T> created(String message, T data) {
        return new ApiResponse<>(
                HttpStatus.CREATED.value(),
                message,
                data
        );
    }

    public static <T> ApiResponse<T> error(
            HttpStatus status,
            String message
    ) {
        return new ApiResponse<>(
                status.value(),
                message,
                null
        );
    }
}
