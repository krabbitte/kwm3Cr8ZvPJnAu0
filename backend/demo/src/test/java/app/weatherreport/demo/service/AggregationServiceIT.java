package app.weatherreport.demo.service;

import app.weatherreport.demo.dto.MetricQuery;
import app.weatherreport.demo.dto.SensorCreateRequest;
import app.weatherreport.demo.dto.SensorDataQueryRequest;
import app.weatherreport.demo.dto.SensorDataQueryResponse;
import app.weatherreport.demo.dto.SensorMetricResult;
import app.weatherreport.demo.dto.SensorReadingCreateRequest;
import app.weatherreport.demo.dto.SensorResponse;
import app.weatherreport.demo.model.MetricStatistic;
import app.weatherreport.demo.model.MetricType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class AggregationServiceIT {

    @Autowired
    private AggregationService aggregationService;

    @Autowired
    private SensorService sensorService;

    @Autowired
    private SensorReadingService sensorReadingService;

    @Test
    void querySensorDataCalculatesAverageCorrectly() {
        // create sensor
        SensorResponse sensor = sensorService.createSensor(
            new SensorCreateRequest("Test Sensor", "Test Location")
        );
        
        // add readings
        LocalDateTime now = LocalDateTime.now();
        SensorReadingCreateRequest request1 = new SensorReadingCreateRequest(sensor.getId(), now.minusHours(2));
        request1.setTemperature(new BigDecimal("20.0"));
        request1.setHumidity(new BigDecimal("60.0"));
        request1.setWindSpeed(new BigDecimal("10.0"));
        sensorReadingService.createReading(request1);
        
        SensorReadingCreateRequest request2 = new SensorReadingCreateRequest(sensor.getId(), now.minusHours(1));
        request2.setTemperature(new BigDecimal("30.0"));
        request2.setHumidity(new BigDecimal("70.0"));
        request2.setWindSpeed(new BigDecimal("20.0"));
        sensorReadingService.createReading(request2);
        
        // query aggregated data
        MetricQuery metricQuery = new MetricQuery(MetricType.TEMPERATURE, MetricStatistic.AVG);
        SensorDataQueryRequest request = new SensorDataQueryRequest(
            List.of(sensor.getId()),
            List.of(metricQuery),
            now.minusDays(1),
            now
        );
        
        SensorDataQueryResponse response = aggregationService.querySensorData(request);
        
        assertNotNull(response);
        assertEquals(1, response.getResults().size());
        
        SensorMetricResult result = response.getResults().get(0);
        assertEquals(sensor.getId(), result.getSensorId());
        assertTrue(result.getMetrics().containsKey("TEMPERATURE_AVG"));
        assertEquals(new BigDecimal("25.00"), result.getMetrics().get("TEMPERATURE_AVG"));
    }

    @Test
    void querySensorDataCalculatesMultipleStatistics() {
        // create sensor
        SensorResponse sensor = sensorService.createSensor(
            new SensorCreateRequest("Test Sensor", "Test Location")
        );
        
        // add readings
        LocalDateTime now = LocalDateTime.now();
        SensorReadingCreateRequest req1 = new SensorReadingCreateRequest(sensor.getId(), now.minusHours(3));
        req1.setTemperature(new BigDecimal("10.0"));
        req1.setHumidity(new BigDecimal("50.0"));
        req1.setWindSpeed(new BigDecimal("5.0"));
        sensorReadingService.createReading(req1);
        
        SensorReadingCreateRequest req2 = new SensorReadingCreateRequest(sensor.getId(), now.minusHours(2));
        req2.setTemperature(new BigDecimal("20.0"));
        req2.setHumidity(new BigDecimal("60.0"));
        req2.setWindSpeed(new BigDecimal("10.0"));
        sensorReadingService.createReading(req2);
        
        SensorReadingCreateRequest req3 = new SensorReadingCreateRequest(sensor.getId(), now.minusHours(1));
        req3.setTemperature(new BigDecimal("30.0"));
        req3.setHumidity(new BigDecimal("70.0"));
        req3.setWindSpeed(new BigDecimal("15.0"));
        sensorReadingService.createReading(req3);
        
        // query with multiple metrics
        List<MetricQuery> metrics = List.of(
            new MetricQuery(MetricType.TEMPERATURE, MetricStatistic.MIN),
            new MetricQuery(MetricType.TEMPERATURE, MetricStatistic.MAX),
            new MetricQuery(MetricType.HUMIDITY, MetricStatistic.AVG)
        );
        
        SensorDataQueryRequest request = new SensorDataQueryRequest(
            List.of(sensor.getId()),
            metrics,
            now.minusDays(1),
            now
        );
        
        SensorDataQueryResponse response = aggregationService.querySensorData(request);
        
        assertNotNull(response);
        SensorMetricResult result = response.getResults().get(0);
        
        assertEquals(0, new BigDecimal("10.00").compareTo(result.getMetrics().get("TEMPERATURE_MIN")));
        assertEquals(0, new BigDecimal("30.00").compareTo(result.getMetrics().get("TEMPERATURE_MAX")));
        assertEquals(0, new BigDecimal("60.00").compareTo(result.getMetrics().get("HUMIDITY_AVG")));
    }
}
