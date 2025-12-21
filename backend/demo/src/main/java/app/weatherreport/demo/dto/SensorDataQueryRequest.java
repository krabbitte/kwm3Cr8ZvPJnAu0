package app.weatherreport.demo.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.util.List;

public class SensorDataQueryRequest {
    @NotEmpty(message = "At least one sensor ID is required")
    private List<Integer> sensorIds;

    @NotEmpty(message = "At least one metric query is required")
    @Valid
    private List<MetricQuery> metrics;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    public SensorDataQueryRequest() {
    }

    public SensorDataQueryRequest(List<Integer> sensorIds, List<MetricQuery> metrics, 
                                  LocalDateTime startDate, LocalDateTime endDate) {
        this.sensorIds = sensorIds;
        this.metrics = metrics;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public List<Integer> getSensorIds() {
        return sensorIds;
    }

    public void setSensorIds(List<Integer> sensorIds) {
        this.sensorIds = sensorIds;
    }

    public List<MetricQuery> getMetrics() {
        return metrics;
    }

    public void setMetrics(List<MetricQuery> metrics) {
        this.metrics = metrics;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
}
