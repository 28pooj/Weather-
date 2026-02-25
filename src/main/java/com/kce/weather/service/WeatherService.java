package com.kce.weather.service;

import com.kce.weather.dto.*;
import java.time.LocalDate;
import org.springframework.data.domain.Page;

public interface WeatherService {

    ApiResponse<?> getByDate(LocalDate date);
    ApiResponse<?> getByRange(LocalDate start, LocalDate end);
    ApiResponse<?> getMonthlyStats(int year);
    ApiResponse<?> getHottestDay(int year);
    ApiResponse<?> getColdestDay(int year);
    ApiResponse<Page<?>> getAll(int page, int size, String sortDir);
}
