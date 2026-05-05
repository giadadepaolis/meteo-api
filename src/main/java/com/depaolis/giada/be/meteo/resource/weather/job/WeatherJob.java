package com.depaolis.giada.be.meteo.resource.weather.job;

import com.depaolis.giada.be.meteo.resource.weather.WeatherService;
import com.depaolis.giada.be.meteo.resource.weather.config.WeatherConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class WeatherJob {

    private final WeatherConfig weatherConfig;
    private final WeatherService weatherService;

    @Scheduled(cron = "0 */1 * * * *")
    public void fetchWeather() {
        log.info("Starting collecting data for configured cities");

        weatherConfig.getCities().forEach((cityName, coords) -> {
            try {
                weatherService.fetchAndSaveWeatherData(cityName, coords[0], coords[1]);
            } catch (Exception e) {
                log.error("Failed job for {}: {}", cityName, e.getMessage());
            }
        });
    }
}
