package app.weatherreport.demo.service;

import app.weatherreport.demo.dto.SensorCreateRequest;
import app.weatherreport.demo.dto.SensorResponse;
import app.weatherreport.demo.model.Sensor;
import app.weatherreport.demo.repository.JpaSensorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SensorServiceTest {

    @Mock
    private JpaSensorRepository sensorRepository;

    @InjectMocks
    private SensorService sensorService;

    @Test
    void createSensor() {
        SensorCreateRequest request = new SensorCreateRequest("test sensor", "test location");
        Sensor sensor = new Sensor("test sensor", "test location");
        sensor.setId(1);
        
        when(sensorRepository.save(any(Sensor.class))).thenReturn(sensor);
        
        SensorResponse response = sensorService.createSensor(request);
        
        assertEquals(1, response.getId());
        assertEquals("Test Sensor", response.getName());
        verify(sensorRepository, times(1)).save(any(Sensor.class));
    }

    @Test
    void getAllSensors() {
        Sensor sensor1 = new Sensor("sensor 1", "location 1");
        sensor1.setId(1);
        Sensor sensor2 = new Sensor("sensor 2", "location 2");
        sensor2.setId(2);
        
        when(sensorRepository.findAll()).thenReturn(Arrays.asList(sensor1, sensor2));
        
        List<SensorResponse> sensors = sensorService.getAllSensors();
        
        assertEquals(2, sensors.size());
        verify(sensorRepository, times(1)).findAll();
    }

    @Test
    void getSensorById() {
        Sensor sensor = new Sensor("test sensor", "test location");
        sensor.setId(1);
        
        when(sensorRepository.findById(1)).thenReturn(Optional.of(sensor));
        
        SensorResponse response = sensorService.getSensorById(1);
        
        assertEquals(1, response.getId());
        assertEquals("test sensor", response.getName());
        verify(sensorRepository, times(1)).findById(1);
    }

    @Test
    void deleteSensor() {
        when(sensorRepository.existsById(1)).thenReturn(true);
        
        sensorService.deleteSensor(1);
        
        verify(sensorRepository, times(1)).existsById(1);
        verify(sensorRepository, times(1)).deleteById(1);
    }
}
