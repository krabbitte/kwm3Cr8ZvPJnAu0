package app.weatherreport.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class SensorCreateRequest {
    @NotBlank(message = "Sensor name must not be blank")
    @Size(max = 255, message = "Sensor name must not exceed 255 characters")
    private String name;

    @Size(max = 255, message = "Location must not exceed 255 characters")
    private String location;

    public SensorCreateRequest(String name, String location) {
        this.name = name;
        this.location = location;
    }

    // Getters/Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
