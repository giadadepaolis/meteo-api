package com.depaolis.giada.be.meteo.resource.weather.dto;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class OpenMeteoResponse {

    @JsonProperty("current_weather_units")
    private WeatherUnits currentUnits;

    @JsonProperty("current_weather")
    private CurrentWeather currentWeather;

    @Data
    public static class WeatherUnits {
        private String time;
        private String interval;
        private String temperature;
        private String windspeed;
        private String winddirection;
        @JsonProperty("is_day")
        private String isDay;
        private String weathercode;
    }

    @Data
    public static class CurrentWeather {
        private String time;
        private Integer interval;
        private Double temperature;
        private Double windspeed;
        private Integer winddirection;
        @JsonProperty("is_day")
        private Integer isDay;
        private Integer weathercode;
    }
}