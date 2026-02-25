package com.example.weather.service;

import com.example.weather.entity.weather;
import java.util.List;

public interface weatherService {

    List<weather> getWeatherByMonth(int year, int month);

    Object getTemperatureStats(int year);

    // NEW METHODS
    List<weather> getAllWeather();

    List<weather> getAllWeatherSorted(String field);

    List<weather> getWeatherByTemperatureRange(Double min, Double max);

}