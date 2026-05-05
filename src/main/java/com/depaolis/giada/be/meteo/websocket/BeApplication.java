package com.depaolis.giada.be.meteo.websocket;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication(scanBasePackages = "com.depaolis.giada.be")
@EnableJpaRepositories(basePackages = "com.depaolis.giada.be.meteo.resource")
@EntityScan(basePackages = "com.depaolis.giada.be.meteo.resource.weather")
public class BeApplication {

    public static void main(String[] args) {
        SpringApplication.run(BeApplication.class, args);
    }

}