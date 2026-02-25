package com.example.weather.serviceImplementation;

import com.example.weather.entity.weather;
import com.example.weather.repository.weatherRepository;
import com.example.weather.service.weatherService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class weatherServiceImpl implements weatherService {

    @Autowired
    private weatherRepository weatherRepository;

  
    @Override
    public List<weather> getWeatherByMonth(int year, int month) {

        LocalDateTime startDate =
                LocalDateTime.of(year, month, 1, 0, 0);

        LocalDateTime endDate =
                startDate.plusMonths(1);

        return weatherRepository
                .findByDatetimeUtcBetween(startDate, endDate);
    }

   
    @Override
    public Map<Integer, Map<String, Double>> getTemperatureStats(int year) {

        LocalDateTime startDate =
                LocalDateTime.of(year, 1, 1, 0, 0);

        LocalDateTime endDate =
                startDate.plusYears(1);

        List<weather> weatherList =
                weatherRepository
                .findByDatetimeUtcBetween(startDate, endDate);


        Map<Integer, List<Double>> monthlyTemperatures =
                weatherList.stream()
                        .filter(w -> w.getTemperature() != null)
                        .collect(Collectors.groupingBy(
                                w -> w.getDatetimeUtc().getMonthValue(),
                                Collectors.mapping(
                                        weather::getTemperature,
                                        Collectors.toList()
                                )
                        ));

        Map<Integer, Map<String, Double>> statistics =
                new HashMap<>();

        for (Map.Entry<Integer, List<Double>> entry :
                monthlyTemperatures.entrySet()) {

            Integer month = entry.getKey();
            List<Double> temperatures = entry.getValue();

            Collections.sort(temperatures);

            double minTemperature = temperatures.get(0);
            double maxTemperature =
                    temperatures.get(temperatures.size() - 1);

            double medianTemperature = calculateMedian(temperatures);

            Map<String, Double> stats = new HashMap<>();
            stats.put("min", minTemperature);
            stats.put("max", maxTemperature);
            stats.put("median", medianTemperature);

            statistics.put(month, stats);
        }

        return statistics;
    }

   
    private double calculateMedian(List<Double> temperatures) {

        int size = temperatures.size();

        if (size % 2 == 0) {
            return (temperatures.get(size / 2 - 1)
                    + temperatures.get(size / 2)) / 2.0;
        } else {
            return temperatures.get(size / 2);
        }
    }

   
    @Override
    public List<weather> getAllWeather() {

        return weatherRepository.findAll();
    }

    
    @Override
    public List<weather> getAllWeatherSorted(String field) {

        return weatherRepository.findAll(
                Sort.by(Sort.Direction.ASC, field)
        );
    }

   
    @Override
    public List<weather> getWeatherByTemperatureRange(
            Double minTemperature,
            Double maxTemperature) {

        return weatherRepository
                .findByTemperatureBetween(
                        minTemperature,
                        maxTemperature
                );
    }

}