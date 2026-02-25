package com.kce.weather.repository;

import com.kce.weather.entity.WeatherRecord;
import com.kce.weather.dto.MonthlyStatsDTO;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface WeatherRepository extends JpaRepository<WeatherRecord, Long> {

    List<WeatherRecord> findByRecordDate(LocalDate date);

    @Query("""
        SELECT w FROM WeatherRecord w
        WHERE w.recordDate BETWEEN :start AND :end
    """)
    List<WeatherRecord> findByDateRange(LocalDate start, LocalDate end);

    @Query("""
        SELECT new com.example.weather.dto.MonthlyStatsDTO(
            MONTH(w.recordDate),
            MAX(w.temperature),
            AVG(w.temperature),
            MIN(w.temperature)
        )
        FROM WeatherRecord w
        WHERE YEAR(w.recordDate)=:year
        GROUP BY MONTH(w.recordDate)
    """)
    List<MonthlyStatsDTO> getMonthlyStats(int year);

    @Query("""
        SELECT w FROM WeatherRecord w
        WHERE YEAR(w.recordDate)=:year
        ORDER BY w.temperature DESC
    """)
    List<WeatherRecord> findHottestDay(int year, Pageable pageable);

    @Query("""
        SELECT w FROM WeatherRecord w
        WHERE YEAR(w.recordDate)=:year
        ORDER BY w.temperature ASC
    """)
    List<WeatherRecord> findColdestDay(int year, Pageable pageable);
}
