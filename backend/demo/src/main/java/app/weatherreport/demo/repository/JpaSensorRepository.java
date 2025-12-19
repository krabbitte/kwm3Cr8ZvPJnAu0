package app.weatherreport.demo.repository;

import app.weatherreport.demo.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaSensorRepository extends JpaRepository<Sensor, Integer> {
    List<Sensor> findByName(String name);
    List<Sensor> findByIdIn(List<Integer> ids);
}
