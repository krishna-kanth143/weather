package com.example.weather.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather")
public class weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "datetime_utc")
    private LocalDateTime datetimeUtc;

    @Column(name = "weather_condition")
    private String weatherCondition;

    private Double temperature;

    private Integer humidity;

    private Double pressure;

    public weather() {}

    public weather(LocalDateTime datetimeUtc,
                   String weatherCondition,
                   Double temperature,
                   Integer humidity,
                   Double pressure) {
        this.datetimeUtc = datetimeUtc;
        this.weatherCondition = weatherCondition;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
    }

    public Long getId() { return id; }

    public LocalDateTime getDatetimeUtc() { return datetimeUtc; }

    public void setDatetimeUtc(LocalDateTime datetimeUtc) {
        this.datetimeUtc = datetimeUtc;
    }

    public String getWeatherCondition() { return weatherCondition; }

    public void setWeatherCondition(String weatherCondition) {
        this.weatherCondition = weatherCondition;
    }

    public Double getTemperature() { return temperature; }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Integer getHumidity() { return humidity; }

    public void setHumidity(Integer humidity) {
        this.humidity = humidity;
    }

    public Double getPressure() { return pressure; }

    public void setPressure(Double pressure) {
        this.pressure = pressure;
    }
}