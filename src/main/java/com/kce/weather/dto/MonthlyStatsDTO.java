package com.kce.weather.dto;
public record MonthlyStatsDTO(
        Integer month,
        Double maxTemp,
        Double avgTemp,
        Double minTemp
) {}