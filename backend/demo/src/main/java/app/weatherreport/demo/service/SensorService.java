package app.weatherreport.demo.service;


import app.weatherreport.demo.repository.jpa.JpaSensorRepository;
import app.weatherreport.demo.dto.SensorCreateRequest;
import app.weatherreport.demo.dto.SensorResponse;
import app.weatherreport.demo.model.Sensor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class SensorService {
    private static final Logger logger = LoggerFactory.getLogger(SensorService.class);

    private final JpaSensorRepository sensorRepository;

    public SensorService(JpaSensorRepository sensorRepository) {
        this.sensorRepository = sensorRepository;
    }

    private SensorResponse mapToSensorResponse(Sensor sensor) {
        return new SensorResponse(
                sensor.getId(),
                sensor.getName(),
                sensor.getLocation(),
                sensor.getCreatedAt()
        );
    }

    public SensorResponse createSensor(SensorCreateRequest request) {
        Sensor sensor = new Sensor(request.getName(), request.getLocation());
        Sensor savedSensor = sensorRepository.save(sensor);
        logger.info("Created new sensor with ID" + savedSensor.getId());
        return mapToSensorResponse(savedSensor);
    }

    @Transactional(readOnly = true)
    public List<SensorResponse> getAllSensors() {
        List<Sensor> sensors = sensorRepository.findAll();
        return sensors.stream()
                .map(this::mapToSensorResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public SensorResponse getSensorById(Integer id) {
        Sensor sensor = sensorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sensor not found with ID: " + id));
        return mapToSensorResponse(sensor);
    }

    @Transactional(readOnly = true)
    public List<SensorResponse> getSensorByIds(List<Integer> ids) {
        List<Sensor> sensors = sensorRepository.findByIdIn(ids);
        return sensors.stream()
                .map(this::mapToSensorResponse)
                .collect(Collectors.toList());
    }

    public void deleteSensor(Integer id) {
        if (!sensorRepository.existsById(id)) {
            throw new RuntimeException("Sensor not found with ID: " + id);
        }
        sensorRepository.deleteById(id);
        logger.info("Deleted sensor with ID" + id);
    }
}
