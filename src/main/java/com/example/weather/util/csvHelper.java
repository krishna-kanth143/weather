package com.example.weather.util;

import com.example.weather.entity.weather;
import com.example.weather.repository.weatherRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class csvHelper {

    @Autowired
    private weatherRepository weatherRepository;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

    public String saveCsv(MultipartFile file) {

        int count = 0;

        try (
            BufferedReader reader =
                new BufferedReader(
                    new InputStreamReader(file.getInputStream()))
        ) {

            String line;

            // skip header
            reader.readLine();

            List<weather> weatherList = new ArrayList<>();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                LocalDateTime dateTime =
                        LocalDateTime.parse(data[0], FORMATTER);

                String weatherCondition = data[1];

                Double temperature = parseDouble(data[11]);
                Integer humidity = parseInteger(data[6]);
                Double pressure = parseDouble(data[8]);

                weather weatherRecord = new weather();

                weatherRecord.setDatetimeUtc(dateTime);
                weatherRecord.setWeatherCondition(weatherCondition);
                weatherRecord.setTemperature(temperature);
                weatherRecord.setHumidity(humidity);
                weatherRecord.setPressure(pressure);

                weatherList.add(weatherRecord);
                count++;
            }

            weatherRepository.saveAll(weatherList);

            return "CSV uploaded successfully. Total records: " + count;

        } catch (Exception e) {
            e.printStackTrace();
            return "Error uploading CSV: " + e.getMessage();
        }
    }

    private Double parseDouble(String value) {

        try {
            if (value == null ||
                value.isEmpty() ||
                value.equals("-9999") ||
                value.equals("N/A")) {

                return null;
            }

            return Double.parseDouble(value);

        } catch (Exception e) {
            return null;
        }
    }

    private Integer parseInteger(String value) {

        try {
            if (value == null ||
                value.isEmpty() ||
                value.equals("-9999") ||
                value.equals("N/A")) {

                return null;
            }

            return Integer.parseInt(value);

        } catch (Exception e) {
            return null;
        }
    }
}