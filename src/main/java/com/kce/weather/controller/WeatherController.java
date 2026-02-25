package com.kce.weather.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.kce.weather.service.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService service;

    @GetMapping("/date")
    public Object getByDate(@RequestParam LocalDate date) {
        return service.getByDate(date);
    }

    @GetMapping("/range")
    public Object getByRange(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {
        return service.getByRange(start, end);
    }

    @GetMapping("/stats/{year}")
    public Object stats(@PathVariable int year) {
        return service.getMonthlyStats(year);
    }

    @GetMapping("/hottest/{year}")
    public Object hottest(@PathVariable int year) {
        return service.getHottestDay(year);
    }

    @GetMapping("/coldest/{year}")
    public Object coldest(@PathVariable int year) {
        return service.getColdestDay(year);
    }

    @GetMapping("/all")
    public Object all(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return service.getAll(page, size, sortDir);
    }
}