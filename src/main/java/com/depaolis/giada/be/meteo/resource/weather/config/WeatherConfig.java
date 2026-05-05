package com.depaolis.giada.be.meteo.resource.weather.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "weather")
@Getter
@Setter
public class WeatherConfig {

    private Map<String, double[]> cities;
}
