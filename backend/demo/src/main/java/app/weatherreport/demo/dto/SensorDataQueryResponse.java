package app.weatherreport.demo.dto;

import java.util.ArrayList;
import java.util.List;

public class SensorDataQueryResponse {
    private List<SensorMetricResult> results;

    public SensorDataQueryResponse() {
        this.results = new ArrayList<>();
    }

    public SensorDataQueryResponse(List<SensorMetricResult> results) {
        this.results = results;
    }

    public List<SensorMetricResult> getResults() {
        return results;
    }

    public void setResults(List<SensorMetricResult> results) {
        this.results = results;
    }

    public void addResult(SensorMetricResult result) {
        this.results.add(result);
    }
}
