package com.depaolis.giada.be.meteo.resource.weather;
import com.depaolis.giada.be.meteo.resource.weather.dto.WeatherAverageDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("Weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;

    /**
     * Endpoint to get the average weather statistics for a specific city
     */
    @GetMapping("/average")
    public ResponseEntity<WeatherAverageDTO> getCityAverage(@RequestParam String city) {
        WeatherAverageDTO dto = weatherService.calculateCityAverage(city);
        if (dto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }
}