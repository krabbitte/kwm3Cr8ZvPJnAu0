package app.weatherreport.demo.service;

import app.weatherreport.demo.dto.SensorReadingCreateRequest;
import app.weatherreport.demo.dto.SensorReadingResponse;
import app.weatherreport.demo.model.Sensor;
import app.weatherreport.demo.model.SensorReading;
import app.weatherreport.demo.repository.JpaSensorReadingRepository;
import app.weatherreport.demo.repository.JpaSensorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SensorReadingServiceTest {

    @Mock
    private JpaSensorReadingRepository readingRepository;

    @Mock
    private JpaSensorRepository sensorRepository;

    @InjectMocks
    private SensorReadingService sensorReadingService;

    @Test
    void createReading() {
        Sensor sensor = new Sensor("test sensor", "test location");
        sensor.setId(1);
        
        SensorReadingCreateRequest request = new SensorReadingCreateRequest(1, LocalDateTime.now());
        request.setTemperature(new BigDecimal("22.5"));
        request.setHumidity(new BigDecimal("65.0"));
        request.setWindSpeed(new BigDecimal("12.3"));
        
        SensorReading reading = new SensorReading(1, request.getTimestamp());
        reading.setId(1);
        reading.setTemperature(request.getTemperature());
        reading.setHumidity(request.getHumidity());
        reading.setWindSpeed(request.getWindSpeed());
        
        when(sensorRepository.findById(1)).thenReturn(Optional.of(sensor));
        when(readingRepository.save(any(SensorReading.class))).thenReturn(reading);
        
        SensorReadingResponse response = sensorReadingService.createReading(request);
        
        assertEquals(1, response.getId());
        assertEquals(1, response.getSensorId());
        assertEquals("test sensor", response.getSensorName());
        verify(sensorRepository, times(1)).findById(1);
        verify(readingRepository, times(1)).save(any(SensorReading.class));
    }

    @Test
    void getReadingsBySensorAndDateRange() {
        Sensor sensor = new Sensor("test sensor", "test location");
        sensor.setId(1);
        
        LocalDateTime start = LocalDateTime.now().minusHours(1);
        LocalDateTime end = LocalDateTime.now();
        
        SensorReading reading1 = new SensorReading(1, start.plusMinutes(10));
        reading1.setId(1);
        SensorReading reading2 = new SensorReading(1, start.plusMinutes(20));
        reading2.setId(2);
        
        when(sensorRepository.findById(1)).thenReturn(Optional.of(sensor));
        when(readingRepository.findBySensorIdAndTimestampBetween(1, start, end))
            .thenReturn(Arrays.asList(reading1, reading2));
        
        List<SensorReadingResponse> readings = sensorReadingService
            .getReadingsBySensorAndDateRange(1, start, end);
        
        assertEquals(2, readings.size());
        verify(sensorRepository, times(1)).findById(1);
        verify(readingRepository, times(1)).findBySensorIdAndTimestampBetween(1, start, end);
    }
}
