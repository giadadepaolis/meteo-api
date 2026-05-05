package com.depaolis.giada.be.meteo.resource.weather;

import com.depaolis.giada.be.meteo.resource.weather.dto.OpenMeteoResponse;
import com.depaolis.giada.be.meteo.resource.weather.dto.WeatherAverageDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class WeatherService {

    private final WeatherRepository weatherRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Fetch current weather from Open-Meteo API and persists it to H2 database
     */
    public void fetchAndSaveWeatherData(String city, double latitude, double longitude) {
        log.info("Fetching weather data for: {} (Lat: {}, Lon: {})", city, latitude, longitude);

        String url = String.format(java.util.Locale.US,"https://api.open-meteo.com/v1/forecast?latitude=%f&longitude=%f&current_weather=true", latitude, longitude);

        try {
            OpenMeteoResponse response = restTemplate.getForObject(url, OpenMeteoResponse.class);

            if (response != null && response.getCurrentWeather() != null) {
                Weather weather = new Weather();
                weather.setCity(city);
                weather.setTemperature(response.getCurrentWeather().getTemperature());
                weather.setWindSpeed(response.getCurrentWeather().getWindspeed());
                weather.setMeasurementTime(LocalDateTime.parse(response.getCurrentWeather().getTime()));

                if (response.getCurrentUnits() != null) {
                    weather.setTemperatureUnit(response.getCurrentUnits().getTemperature());
                    weather.setWindSpeedUnit(response.getCurrentUnits().getWindspeed());
                }

                weatherRepository.save(weather);
                log.info("Successfully saved weather data for {}", city);
            }
        } catch (Exception e) {
            log.error("Failed to save weather for {}: {}", city, e.getMessage());
        }
    }

    /**
     * Calculate the average statistics for a given city from the stored measurements
     */
    public WeatherAverageDTO calculateCityAverage(String city) {
        log.debug("Calculating averages for: {}", city);

        List<Weather> measurements = weatherRepository.findByCity(city);

        if (measurements.isEmpty()) {
            log.warn("No data found in database for city: {}", city);
            return null;
        }

        double avgTemp = measurements.stream()
                .mapToDouble(Weather::getTemperature)
                .filter(java.util.Objects::nonNull)
                .average()
                .orElse(0.0);

        double avgWind = measurements.stream()
                .mapToDouble(Weather::getWindSpeed)
                .filter(java.util.Objects::nonNull)
                .average()
                .orElse(0.0);

        avgTemp = Math.round(avgTemp * 100.0) / 100.0;
        avgWind = Math.round(avgWind * 100.0) / 100.0;

        WeatherAverageDTO dto = new WeatherAverageDTO();
        dto.setCityName(city);
        dto.setAverageTemperature(avgTemp);
        dto.setAverageWindSpeed(avgWind);

        dto.setTemperatureUnit(measurements.getFirst().getTemperatureUnit());
        dto.setWindSpeedUnit(measurements.getFirst().getWindSpeedUnit());
        dto.setTotalMeasurements(measurements.size());

        return dto;
    }
}