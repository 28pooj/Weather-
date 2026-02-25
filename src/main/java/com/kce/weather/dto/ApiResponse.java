package com.kce.weather.dto;
import java.time.LocalDateTime;

public record ApiResponse<T>(
        String status,
        LocalDateTime timestamp,
        T data
) {}
