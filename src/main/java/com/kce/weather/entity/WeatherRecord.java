package com.kce.weather.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "weather_record",
       indexes = @Index(name = "idx_record_date", columnList = "recordDate"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeatherRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate recordDate;

    private Double temperature;
    private Double humidity;
    private Double pressure;
    private Double heatIndex;
    private String weatherCondition;
}