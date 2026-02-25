package com.example.weather.repository;

import com.example.weather.entity.weather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface weatherRepository extends JpaRepository<weather, Long> {

    
    List<weather> findByDatetimeUtcBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    
    List<weather> findByTemperatureBetween(
            Double minTemp,
            Double maxTemp
    );

}