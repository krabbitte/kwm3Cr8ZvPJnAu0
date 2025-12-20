package app.weatherreport.demo.exception;

public class SensorNotFoundException extends RuntimeException {
    
    public SensorNotFoundException(String message) {
        super(message);
    }
    
    public SensorNotFoundException(Integer sensorId) {
        super("Sensor not found with ID: " + sensorId);
    }
    
    public SensorNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
