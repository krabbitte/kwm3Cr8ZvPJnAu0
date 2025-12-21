package app.weatherreport.demo.service;

import app.weatherreport.demo.dto.MetricQuery;
import app.weatherreport.demo.dto.SensorDataQueryRequest;
import app.weatherreport.demo.dto.SensorDataQueryResponse;
import app.weatherreport.demo.exception.InvalidDateRangeException;
import app.weatherreport.demo.exception.SensorNotFoundException;
import app.weatherreport.demo.model.MetricStatistic;
import app.weatherreport.demo.model.MetricType;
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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AggregationServiceTest {

    @Mock
    private JpaSensorReadingRepository readingRepository;

    @Mock
    private JpaSensorRepository sensorRepository;

    @InjectMocks
    private AggregationService aggregationService;

    @Test
    void querySensorDataWithValidRequest() {
        Sensor sensor = new Sensor("Test Sensor", "Location");
        sensor.setId(1);
        
        SensorReading reading1 = new SensorReading(1, LocalDateTime.now());
        reading1.setTemperature(new BigDecimal("20.0"));
        reading1.setHumidity(new BigDecimal("60.0"));
        reading1.setWindSpeed(new BigDecimal("10.0"));
        
        SensorReading reading2 = new SensorReading(1, LocalDateTime.now());
        reading2.setTemperature(new BigDecimal("25.0"));
        reading2.setHumidity(new BigDecimal("65.0"));
        reading2.setWindSpeed(new BigDecimal("15.0"));
        
        MetricQuery metricQuery = new MetricQuery(MetricType.TEMPERATURE, MetricStatistic.AVG);
        SensorDataQueryRequest request = new SensorDataQueryRequest(
            List.of(1), 
            List.of(metricQuery),
            LocalDateTime.now().minusDays(1),
            LocalDateTime.now()
        );
        
        when(sensorRepository.findByIdIn(anyList())).thenReturn(List.of(sensor));
        when(readingRepository.findBySensorIdsAndDateRange(anyList(), any(), any()))
            .thenReturn(Arrays.asList(reading1, reading2));
        
        SensorDataQueryResponse response = aggregationService.querySensorData(request);
        
        assertNotNull(response);
        assertEquals(1, response.getResults().size());
        verify(sensorRepository, times(1)).findByIdIn(anyList());
        verify(readingRepository, times(1)).findBySensorIdsAndDateRange(anyList(), any(), any());
    }

    @Test
    void querySensorDataThrowsExceptionForInvalidSensor() {
        MetricQuery metricQuery = new MetricQuery(MetricType.TEMPERATURE, MetricStatistic.AVG);
        SensorDataQueryRequest request = new SensorDataQueryRequest(
            List.of(999), 
            List.of(metricQuery),
            LocalDateTime.now().minusDays(1),
            LocalDateTime.now()
        );
        
        when(sensorRepository.findByIdIn(anyList())).thenReturn(List.of());
        
        assertThrows(SensorNotFoundException.class, () -> {
            aggregationService.querySensorData(request);
        });
    }

    @Test
    void querySensorDataThrowsExceptionForInvalidDateRange() {
        MetricQuery metricQuery = new MetricQuery(MetricType.TEMPERATURE, MetricStatistic.AVG);
        SensorDataQueryRequest request = new SensorDataQueryRequest(
            List.of(1), 
            List.of(metricQuery),
            LocalDateTime.now(),
            LocalDateTime.now().minusDays(1)
        );
        
        assertThrows(InvalidDateRangeException.class, () -> {
            aggregationService.querySensorData(request);
        });
    }
}
