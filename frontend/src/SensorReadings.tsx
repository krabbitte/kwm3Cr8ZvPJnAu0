import { Sensor, SensorReading } from './types';

interface SensorReadingsProps {
  sensor: Sensor | null;
  readings: SensorReading[];
  loading: boolean;
}

function SensorReadings({ sensor, readings, loading }: SensorReadingsProps) {
  if (!sensor) {
    return null;
  }

  return (
    <div>
      <h2>Readings for {sensor.name}</h2>
      {loading ? (
        <p>Loading readings...</p>
      ) : !Array.isArray(readings) || readings.length === 0 ? (
        <p>No readings found</p>
      ) : (
        <ul>
          {readings.map(reading => (
            <li key={reading.id}>
              <div><strong>Time:</strong> {new Date(reading.timestamp).toLocaleString()}</div>
              <div><strong>Temperature:</strong> {reading.temperature}°C</div>
              <div><strong>Humidity:</strong> {reading.humidity}%</div>
              <div><strong>Wind Speed:</strong> {reading.windSpeed} m/s</div>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default SensorReadings;
