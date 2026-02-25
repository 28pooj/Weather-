package com.kce.weather.dto;
import java.time.LocalDate;

public record WeatherResponseDTO(
        LocalDate date,
        Double temperature,
        Double humidity,
        Double pressure,
        String condition
) {}