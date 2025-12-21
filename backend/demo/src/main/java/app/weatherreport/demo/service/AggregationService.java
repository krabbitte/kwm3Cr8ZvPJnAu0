package app.weatherreport.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import app.weatherreport.demo.dto.MetricQuery;
import app.weatherreport.demo.dto.SensorDataQueryRequest;
import app.weatherreport.demo.dto.SensorDataQueryResponse;
import app.weatherreport.demo.dto.SensorMetricResult;
import app.weatherreport.demo.exception.InvalidDateRangeException;
import app.weatherreport.demo.exception.SensorNotFoundException;
import app.weatherreport.demo.model.MetricStatistic;
import app.weatherreport.demo.model.MetricType;
import app.weatherreport.demo.model.Sensor;
import app.weatherreport.demo.model.SensorReading;
import app.weatherreport.demo.repository.JpaSensorReadingRepository;
import app.weatherreport.demo.repository.JpaSensorRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class AggregationService {

    private final JpaSensorReadingRepository readingRepository;
    private final JpaSensorRepository sensorRepository;

    public AggregationService(JpaSensorReadingRepository readingRepository, 
                             JpaSensorRepository sensorRepository) {
        this.readingRepository = readingRepository;
        this.sensorRepository = sensorRepository;
    }


    @Transactional(readOnly = true)
    public SensorDataQueryResponse querySensorData(SensorDataQueryRequest request) {
        // Default to past month if dates not provided
        LocalDateTime startDate = request.getStartDate();
        LocalDateTime endDate = request.getEndDate();
        
        if (startDate == null || endDate == null) {
            endDate = LocalDateTime.now();
            startDate = endDate.minusMonths(1);
        }
        
        validateDateRange(startDate, endDate);
        
        // validate that all sensors exist
        List<Sensor> sensors = sensorRepository.findByIdIn(request.getSensorIds());
        if (sensors.size() != request.getSensorIds().size()) {
            throw new SensorNotFoundException("One or more sensor IDs not found");
        }
        
        // create a map of sensor ID to sensor name
        Map<Integer, String> sensorNameMap = sensors.stream()
            .collect(Collectors.toMap(Sensor::getId, Sensor::getName));
        
        //fetch readings in the date range for all requested sensors 
        List<SensorReading> readings = readingRepository.findBySensorIdsAndDateRange(
            request.getSensorIds(), 
            startDate, 
            endDate
        );
        
        // group readings by sensor ID
        Map<Integer, List<SensorReading>> readingsBySensor = readings.stream()
            .collect(Collectors.groupingBy(SensorReading::getSensorId));
        
        // build response with aggregated metrics for each sensor
        SensorDataQueryResponse response = new SensorDataQueryResponse();
        
        for (Integer sensorId : request.getSensorIds()) {
            String sensorName = sensorNameMap.get(sensorId);
            SensorMetricResult result = new SensorMetricResult(sensorId, sensorName);
            
            List<SensorReading> sensorReadings = readingsBySensor.get(sensorId);
            
            // if no readings found for this sensor, add empty result
            if (sensorReadings == null || sensorReadings.isEmpty()) {
                response.addResult(result);
                continue;
            }
            
            // calculate each requested metric
            for (MetricQuery metricQuery : request.getMetrics()) {
                String metricKey = metricQuery.getType().name() + "_" + metricQuery.getStatistic().name();
                BigDecimal metricValue = calculateMetric(
                    sensorReadings, 
                    metricQuery.getType(), 
                    metricQuery.getStatistic()
                );
                
                if (metricValue != null) {
                    result.addMetric(metricKey, metricValue);
                }
            }
            
            response.addResult(result);
        }
        
        return response;
    }

    private void validateDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        if (startDate.isAfter(endDate)) {
            throw new InvalidDateRangeException("Start date must be before end date");
        }
        
        Duration duration = Duration.between(startDate, endDate);
        long days = duration.toDays();
        
        if (days < 1) {
            throw new InvalidDateRangeException("Date range must be at least 1 day");
        }
        
        if (days > 31) {
            throw new InvalidDateRangeException("Date range cannot exceed 31 days");
        }
    }

    private BigDecimal calculateMetric(List<SensorReading> readings, 
                                      MetricType metricType, 
                                      MetricStatistic statistic) {
        // find getter for metric type
        Function<SensorReading, BigDecimal> metricGetter = null;
        switch (metricType) {
            case TEMPERATURE -> metricGetter = SensorReading::getTemperature;
            case HUMIDITY -> metricGetter = SensorReading::getHumidity;
            case WIND_SPEED -> metricGetter = SensorReading::getWindSpeed;
            default -> throw new IllegalArgumentException("Unsupported metric type");
        };

        // get values for the specific metric type
        List<BigDecimal> values = readings.stream()
            .map(metricGetter)
            .filter(value -> value != null)
            .collect(Collectors.toList());
        
        if (values.isEmpty()) {
            return null;
        }
        
        // calculate the statistic
        return switch (statistic) {
            case MIN -> values.stream()
                .min(BigDecimal::compareTo)
                .orElse(null);
            case MAX -> values.stream()
                .max(BigDecimal::compareTo)
                .orElse(null);
            case SUM -> values.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            case AVG -> {
                BigDecimal sum = values.stream()
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                yield sum.divide(
                    BigDecimal.valueOf(values.size()), 
                    2, 
                    RoundingMode.HALF_UP
                );
            }
        };
    }
}
