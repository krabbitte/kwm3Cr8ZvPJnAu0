package app.weatherreport.demo.service;

import app.weatherreport.demo.dto.SensorCreateRequest;
import app.weatherreport.demo.dto.SensorResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class SensorServiceIT {

    @Autowired
    private SensorService sensorService;

    @Test
    void createAndRetrieveSensor() {
        // create sensor
        SensorCreateRequest request = new SensorCreateRequest("test sensor", "test location");
        SensorResponse created = sensorService.createSensor(request);
        
        assertNotNull(created.getId());
        assertEquals("test sensor", created.getName());
        assertEquals("test location", created.getLocation());
        
        // retrieve sensor
        SensorResponse retrieved = sensorService.getSensorById(created.getId());
        
        assertEquals(created.getId(), retrieved.getId());
        assertEquals("test sensor", retrieved.getName());
        assertEquals("test location", retrieved.getLocation());
    }

    @Test
    void getAllSensorsFromDatabase() {
        // create sensors
        sensorService.createSensor(new SensorCreateRequest("sensor 1", "location 1"));
        sensorService.createSensor(new SensorCreateRequest("sensor 2", "location 2"));
        
        // retrieve sensors
        List<SensorResponse> sensors = sensorService.getAllSensors();
        
        assertTrue(sensors.size() >= 2);
    }

    @Test
    void deleteSensorFromDatabase() {
        // create sensor
        SensorCreateRequest request = new SensorCreateRequest("test sensor", "test location");
        SensorResponse created = sensorService.createSensor(request);
        
        // delete sensor
        sensorService.deleteSensor(created.getId());
        
        // check deleted
        assertThrows(RuntimeException.class, () -> {
            sensorService.getSensorById(created.getId());
        });
    }
}
