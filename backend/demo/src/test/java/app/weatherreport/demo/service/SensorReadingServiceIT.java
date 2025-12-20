package app.weatherreport.demo.service;

import app.weatherreport.demo.dto.SensorCreateRequest;
import app.weatherreport.demo.dto.SensorReadingCreateRequest;
import app.weatherreport.demo.dto.SensorReadingResponse;
import app.weatherreport.demo.dto.SensorResponse;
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
class SensorReadingServiceIT {

    @Autowired
    private SensorReadingService sensorReadingService;

    @Autowired
    private SensorService sensorService;

    @Test
    void createAndRetrieveReading() {
        // create sensor
        SensorResponse sensor = sensorService.createSensor(
            new SensorCreateRequest("test sensor", "test location"));
        
        // create reading
        SensorReadingCreateRequest request = new SensorReadingCreateRequest(
            sensor.getId(), LocalDateTime.now().minusHours(1));
        request.setTemperature(new BigDecimal("22.5"));
        request.setHumidity(new BigDecimal("65.0"));
        request.setWindSpeed(new BigDecimal("12.3"));
        
        SensorReadingResponse created = sensorReadingService.createReading(request);
        
        assertNotNull(created.getId());
        assertEquals(sensor.getId(), created.getSensorId());
        assertEquals("test sensor", created.getSensorName());
        assertEquals(new BigDecimal("22.5"), created.getTemperature());
    }

    @Test
    void getReadingsByDateRange() {
        // create sensor
        SensorResponse sensor = sensorService.createSensor(
            new SensorCreateRequest("test sensor", "test location"));
        
        LocalDateTime now = LocalDateTime.now();
        
        // create readings
        SensorReadingCreateRequest req1 = new SensorReadingCreateRequest(sensor.getId(), now.minusMinutes(30));
        req1.setTemperature(new BigDecimal("20.0"));
        req1.setHumidity(new BigDecimal("60.0"));
        req1.setWindSpeed(new BigDecimal("10.0"));
        
        SensorReadingCreateRequest req2 = new SensorReadingCreateRequest(sensor.getId(), now.minusMinutes(15));
        req2.setTemperature(new BigDecimal("21.0"));
        req2.setHumidity(new BigDecimal("61.0"));
        req2.setWindSpeed(new BigDecimal("11.0"));
        
        sensorReadingService.createReading(req1);
        sensorReadingService.createReading(req2);
        
        // retrieve readings
        List<SensorReadingResponse> readings = sensorReadingService
            .getReadingsBySensorAndDateRange(sensor.getId(), now.minusHours(1), now);
        
        assertTrue(readings.size() >= 2);
        assertEquals("test sensor", readings.get(0).getSensorName());
    }
}
