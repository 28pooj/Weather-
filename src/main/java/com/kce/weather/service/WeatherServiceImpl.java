package com.kce.weather.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;

import com.kce.weather.repository.*;
import com.kce.weather.entity.*;
import com.kce.weather.dto.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherServiceImpl implements WeatherService {

    private final WeatherRepository repo;

    private WeatherResponseDTO map(WeatherRecord w) {
        return new WeatherResponseDTO(
                w.getRecordDate(),
                w.getTemperature(),
                w.getHumidity(),
                w.getPressure(),
                w.getWeatherCondition()
        );
    }

    @Override
    public ApiResponse<?> getByDate(LocalDate date) {
        List<?> data = repo.findByRecordDate(date)
                .stream().map(this::map).toList();
        return new ApiResponse<>("success", LocalDateTime.now(), data);
    }

    @Override
    public ApiResponse<?> getByRange(LocalDate start, LocalDate end) {
        List<?> data = repo.findByDateRange(start, end)
                .stream().map(this::map).toList();
        return new ApiResponse<>("success", LocalDateTime.now(), data);
    }

    @Override
    public ApiResponse<?> getMonthlyStats(int year) {
        return new ApiResponse<>("success", LocalDateTime.now(),
                repo.getMonthlyStats(year));
    }

    @Override
    public ApiResponse<?> getHottestDay(int year) {
        Pageable limit = PageRequest.of(0, 1);
        WeatherRecord w = repo.findHottestDay(year, limit).get(0);
        return new ApiResponse<>("success", LocalDateTime.now(), map(w));
    }

    @Override
    public ApiResponse<?> getColdestDay(int year) {
        Pageable limit = PageRequest.of(0, 1);
        WeatherRecord w = repo.findColdestDay(year, limit).get(0);
        return new ApiResponse<>("success", LocalDateTime.now(), map(w));
    }

    @Override
    public ApiResponse<Page<?>> getAll(int page, int size, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ?
                Sort.by("temperature").descending() :
                Sort.by("temperature").ascending();

        Page<WeatherRecord> records =
                repo.findAll(PageRequest.of(page, size, sort));

        Page<?> mapped = records.map(this::map);

        return new ApiResponse<>("success", LocalDateTime.now(), mapped);
    }
}