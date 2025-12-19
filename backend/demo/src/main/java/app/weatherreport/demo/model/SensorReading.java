package app.weatherreport.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sensor_readings")
public class SensorReading {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "sensor_id", nullable = false)
    private Integer sensorId;
    
    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;
    
    @Column(name = "temperature", precision = 5, scale = 2)
    private BigDecimal temperature;
    
    @Column(name = "humidity", precision = 5, scale = 2)
    private BigDecimal humidity;
    
    @Column(name = "wind_speed", precision = 5, scale = 2)
    private BigDecimal windSpeed;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    public SensorReading() {
    }
    
    public SensorReading(Integer sensorId, LocalDateTime timestamp) {
        this.sensorId = sensorId;
        this.timestamp = timestamp;
        this.createdAt = LocalDateTime.now();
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
