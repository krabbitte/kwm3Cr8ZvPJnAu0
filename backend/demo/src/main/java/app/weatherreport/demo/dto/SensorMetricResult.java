package app.weatherreport.demo.dto;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class SensorMetricResult {
    private Integer sensorId;
    private String sensorName;
    private Map<String, BigDecimal> metrics;

    public SensorMetricResult() {
        this.metrics = new HashMap<>();
    }

    public SensorMetricResult(Integer sensorId, String sensorName) {
        this.sensorId = sensorId;
        this.sensorName = sensorName;
        this.metrics = new HashMap<>();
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

    public Map<String, BigDecimal> getMetrics() {
        return metrics;
    }

    public void setMetrics(Map<String, BigDecimal> metrics) {
        this.metrics = metrics;
    }

    public void addMetric(String key, BigDecimal value) {
        this.metrics.put(key, value);
    }
}
