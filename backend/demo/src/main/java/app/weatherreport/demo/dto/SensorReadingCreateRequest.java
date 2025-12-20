package app.weatherreport.demo.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SensorReadingCreateRequest {
    
    @NotNull(message = "Sensor ID is required")
    private Integer sensorId;
    
    @NotNull(message = "Timestamp is required")
    private LocalDateTime timestamp;
    
    @NotNull(message = "Temperature is required")
    private BigDecimal temperature;
    
    @NotNull(message = "Humidity is required")
    private BigDecimal humidity;
    
    @NotNull(message = "Wind speed is required")
    private BigDecimal windSpeed;
    
    public SensorReadingCreateRequest() {
    }
    
    public SensorReadingCreateRequest(Integer sensorId, LocalDateTime timestamp) {
        this.sensorId = sensorId;
        this.timestamp = timestamp;
    }
    
    // Getters/Setters
    public Integer getSensorId() {
        return sensorId;
    }
    
    public void setSensorId(Integer sensorId) {
        this.sensorId = sensorId;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public BigDecimal getTemperature() {
        return temperature;
    }
    
    public void setTemperature(BigDecimal temperature) {
        this.temperature = temperature;
    }
    
    public BigDecimal getHumidity() {
        return humidity;
    }
    
    public void setHumidity(BigDecimal humidity) {
        this.humidity = humidity;
    }
    
    public BigDecimal getWindSpeed() {
        return windSpeed;
    }
    
    public void setWindSpeed(BigDecimal windSpeed) {
        this.windSpeed = windSpeed;
    }
}
