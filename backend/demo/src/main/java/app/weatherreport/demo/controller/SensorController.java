package app.weatherreport.demo.controller;

import app.weatherreport.demo.dto.SensorCreateRequest;
import app.weatherreport.demo.dto.SensorResponse;
import app.weatherreport.demo.service.SensorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sensors")
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    @GetMapping
    public ResponseEntity<List<SensorResponse>> getAllSensors() {
        List<SensorResponse> sensors = sensorService.getAllSensors();
        return ResponseEntity.ok(sensors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SensorResponse> getSensorById(@PathVariable Integer id) {
        SensorResponse sensor = sensorService.getSensorById(id);
        return ResponseEntity.ok(sensor);
    }

    @PostMapping
    public ResponseEntity<SensorResponse> createSensor(@Valid @RequestBody SensorCreateRequest request) {
        SensorResponse createdSensor = sensorService.createSensor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSensor);
    }
}
