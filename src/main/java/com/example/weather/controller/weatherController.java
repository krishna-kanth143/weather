package com.example.weather.controller;

import com.example.weather.entity.weather;
import com.example.weather.service.weatherService;
import com.example.weather.util.csvHelper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class weatherController {

    @Autowired
    private weatherService weatherService;

    @Autowired
    private csvHelper csvHelper;

    @PostMapping("/upload")
    public String uploadCsv(@RequestParam("file") MultipartFile file) {

        return csvHelper.saveCsv(file);
    }

    @GetMapping("/all")
    public List<weather> fetchAllWeatherRecords() {

        return weatherService.getAllWeather();
    }

    @GetMapping("/sort")
    public List<weather> fetchSortedWeatherRecords(
            @RequestParam String field) {

        return weatherService.getAllWeatherSorted(field);
    }

    @GetMapping("/filter/temp")
    public List<weather> fetchWeatherByTemperatureRange(
            @RequestParam Double min,
            @RequestParam Double max) {

        return weatherService.getWeatherByTemperatureRange(min, max);
    }

    @GetMapping("/month")
    public List<weather> fetchWeatherByMonth(
            @RequestParam int year,
            @RequestParam int month) {

        return weatherService.getWeatherByMonth(year, month);
    }

    @GetMapping("/temperature-stats")
    public Object fetchTemperatureStatistics(
            @RequestParam int year) {

        return weatherService.getTemperatureStats(year);
    }
}