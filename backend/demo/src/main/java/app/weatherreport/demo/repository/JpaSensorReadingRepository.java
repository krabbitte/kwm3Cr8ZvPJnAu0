package app.weatherreport.demo.repository;

import app.weatherreport.demo.model.SensorReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface JpaSensorReadingRepository extends JpaRepository<SensorReading, Long> {
    
    List<SensorReading> findBySensorIdAndTimestampBetween(
        Integer sensorId, 
        LocalDateTime startDate, 
        LocalDateTime endDate
    );
    
    @Query("SELECT sr FROM SensorReading sr WHERE sr.sensorId IN :sensorIds " +
           "AND sr.timestamp BETWEEN :startDate AND :endDate")
    List<SensorReading> findBySensorIdsAndDateRange(
        @Param("sensorIds") List<Integer> sensorIds,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    void deleteByTimestampBefore(LocalDateTime date);
}
