package app.weatherreport.demo.controller;

import app.weatherreport.demo.dto.SensorDataQueryRequest;
import app.weatherreport.demo.dto.SensorDataQueryResponse;
import app.weatherreport.demo.service.AggregationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sensor-data")
public class SensorDataController {

    private final AggregationService aggregationService;

    public SensorDataController(AggregationService aggregationService) {
        this.aggregationService = aggregationService;
    }

    @PostMapping("/query")
    public ResponseEntity<SensorDataQueryResponse> querySensorData(
            @Valid @RequestBody SensorDataQueryRequest request) {
        SensorDataQueryResponse response = aggregationService.querySensorData(request);
        return ResponseEntity.ok(response);
    }
}
