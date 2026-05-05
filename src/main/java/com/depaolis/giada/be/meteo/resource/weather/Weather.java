package com.depaolis.giada.be.meteo.resource.weather;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "WEATHERS")
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "CITY", nullable = false)
    private String city;

    @Column(name = "TEMPERATURE")
    private Double temperature;

    @Column(name = "WIND_SPEED")
    private Double windSpeed;

    @Column(name = "TEMPERATURE_UNIT")
    private String temperatureUnit;

    @Column(name = "WIND_SPEED_UNIT")
    private String windSpeedUnit;

    @Column(name = "MEASUREMENT_TIME")
    private LocalDateTime measurementTime;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt = LocalDateTime.now();

}