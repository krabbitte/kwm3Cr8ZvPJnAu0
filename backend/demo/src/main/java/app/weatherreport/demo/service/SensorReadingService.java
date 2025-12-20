package app.weatherreport.demo.service;

import app.weatherreport.demo.dto.SensorReadingCreateRequest;
import app.weatherreport.demo.dto.SensorReadingResponse;
import app.weatherreport.demo.exception.SensorNotFoundException;
import app.weatherreport.demo.model.Sensor;
import app.weatherreport.demo.model.SensorReading;
import app.weatherreport.demo.repository.JpaSensorReadingRepository;
import app.weatherreport.demo.repository.JpaSensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class SensorReadingService {    
    private final JpaSensorReadingRepository readingRepository;
    private final JpaSensorRepository sensorRepository;
    
    public SensorReadingService(JpaSensorReadingRepository readingRepository,
                               JpaSensorRepository sensorRepository) {
        this.readingRepository = readingRepository;
        this.sensorRepository = sensorRepository;
    }
    
    public SensorReadingResponse createReading(SensorReadingCreateRequest request) {        
        // verify sensor exists
        Sensor sensor = sensorRepository.findById(request.getSensorId())
            .orElseThrow(() -> new SensorNotFoundException(request.getSensorId()));
        
        // create reading
        SensorReading reading = new SensorReading();
        reading.setSensorId(request.getSensorId());
        reading.setTimestamp(request.getTimestamp());
        reading.setTemperature(request.getTemperature());
        reading.setHumidity(request.getHumidity());
        reading.setWindSpeed(request.getWindSpeed());
        reading.setCreatedAt(LocalDateTime.now());
        
        SensorReading saved = readingRepository.save(reading);
        
        return mapToSensorReadingResponse(saved, sensor);
    }
    
    public List<SensorReadingResponse> createReadings(List<SensorReadingCreateRequest> requests) {
        return requests.stream()
            .map(this::createReading)
            .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<SensorReadingResponse> getReadingsBySensorAndDateRange(
            Integer sensorId, 
            LocalDateTime startDate, 
            LocalDateTime endDate) {
        
        // verify sensor exists
        Sensor sensor = sensorRepository.findById(sensorId)
            .orElseThrow(() -> new SensorNotFoundException(sensorId));
        
        // fetch readings
        List<SensorReading> readings = readingRepository
            .findBySensorIdAndTimestampBetween(sensorId, startDate, endDate);
        
        return readings.stream()
            .map(reading -> mapToSensorReadingResponse(reading, sensor))
            .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<SensorReadingResponse> getReadingsByMultipleSensorsAndDateRange(
            List<Integer> sensorIds,
            LocalDateTime startDate,
            LocalDateTime endDate) {
                
        List<SensorReading> readings = readingRepository
            .findBySensorIdsAndDateRange(sensorIds, startDate, endDate);
        
        // get all sensors for name mapping
        List<Sensor> sensors = sensorRepository.findByIdIn(sensorIds);
        
        return readings.stream()
            .map(reading -> {
                Sensor sensor = sensors.stream()
                    .filter(s -> s.getId().equals(reading.getSensorId()))
                    .findFirst()
                    .orElse(null);
                return mapToSensorReadingResponse(reading, sensor);
            })
            .collect(Collectors.toList());
    }

    private SensorReadingResponse mapToSensorReadingResponse(SensorReading reading, Sensor sensor) {
        SensorReadingResponse response = new SensorReadingResponse();
        response.setId(reading.getId());
        response.setSensorId(reading.getSensorId());
        response.setSensorName(sensor != null ? sensor.getName() : null);
        response.setTimestamp(reading.getTimestamp());
        response.setTemperature(reading.getTemperature());
        response.setHumidity(reading.getHumidity());
        response.setWindSpeed(reading.getWindSpeed());
        response.setCreatedAt(reading.getCreatedAt());
        return response;
    }
}
