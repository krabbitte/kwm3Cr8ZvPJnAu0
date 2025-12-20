package app.weatherreport.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SensorReadingResponse {
    
    private Integer id;
    private Integer sensorId;
    private String sensorName;
    private LocalDateTime timestamp;
    private BigDecimal temperature;
    private BigDecimal humidity;
    private BigDecimal windSpeed;
    private LocalDateTime createdAt;
    
    public SensorReadingResponse() {
    }
    
    // Getters/Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Integer getSensorId() {
        return sensorId;
    }
    
    public void setSensorId(Integer sensorId) {
        this.sensorId = sensorId;
    }
    
    public String getSensorName() {
        return sensorName;
    }
    
    public void setSensorName(String sensorName) {
        this.sensorName = sensorName;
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
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
