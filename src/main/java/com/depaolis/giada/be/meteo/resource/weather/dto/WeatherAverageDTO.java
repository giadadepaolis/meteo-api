package com.depaolis.giada.be.meteo.resource.weather.dto;

import lombok.Data;

@Data
public class WeatherAverageDTO {

    private String cityName;

    private Double averageTemperature;

    private String temperatureUnit;

    private Double averageWindSpeed;

    private String windSpeedUnit;

    private Integer totalMeasurements;
}
