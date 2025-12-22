package app.weatherreport.demo.controller;

import java.time.LocalDateTime;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import app.weatherreport.demo.dto.SensorReadingCreateRequest;
import app.weatherreport.demo.dto.SensorReadingResponse;
import app.weatherreport.demo.service.SensorReadingService;

import java.util.List;

@RestController
@RequestMapping("/sensor-readings")
public class SensorReadingController {
    private final SensorReadingService sensorReadingService;

    public SensorReadingController(SensorReadingService sensorReadingService) {
        this.sensorReadingService = sensorReadingService;
    }

    @PostMapping
    public ResponseEntity<SensorReadingResponse> createSensorReading(
        @Valid @RequestBody SensorReadingCreateRequest request) {

        SensorReadingResponse createdReading = sensorReadingService.createReading(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdReading);
    }

    @GetMapping
    public ResponseEntity<List<SensorReadingResponse>> getSensorReadings(
        @RequestParam Integer sensorId,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {

        List<SensorReadingResponse> readings = sensorReadingService
        .getReadingsBySensorAndDateRange(sensorId, startTime, endTime);
        return ResponseEntity.ok(readings);
    }

    @GetMapping("/multiple")
    public ResponseEntity<List<SensorReadingResponse>> getReadingsForMultipleSensors(
        @RequestParam List<Integer> sensorIds,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {

        List<SensorReadingResponse> readings = sensorReadingService
        .getReadingsByMultipleSensorsAndDateRange(sensorIds, startTime, endTime);
        return ResponseEntity.ok(readings);
    }
}
