package app.weatherreport.demo.dto;

import app.weatherreport.demo.model.MetricStatistic;
import app.weatherreport.demo.model.MetricType;
import jakarta.validation.constraints.NotNull;

public class MetricQuery {
    @NotNull(message = "Metric type is required")
    private MetricType type;

    @NotNull(message = "Statistic is required")
    private MetricStatistic statistic;

    public MetricQuery() {
    }

    public MetricQuery(MetricType type, MetricStatistic statistic) {
        this.type = type;
        this.statistic = statistic;
    }

    public MetricType getType() {
        return type;
    }

    public void setType(MetricType type) {
        this.type = type;
    }

    public MetricStatistic getStatistic() {
        return statistic;
    }

    public void setStatistic(MetricStatistic statistic) {
        this.statistic = statistic;
    }
}
