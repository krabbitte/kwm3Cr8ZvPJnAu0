import { Sensor } from './types';

interface SensorListProps {
  sensors: Sensor[];
  selectedSensor: Sensor | null;
  onSensorClick: (sensor: Sensor) => void;
}

function SensorList({ sensors, selectedSensor, onSensorClick }: SensorListProps) {
  if (!Array.isArray(sensors) || sensors.length === 0) {
    return <p>No sensors found</p>;
  }

  return (
    <div data-testid="sensor-list">
      <h2>Sensors</h2>
      <ul>
        {sensors.map(sensor => (
          <li 
            key={sensor.id}
            data-testid={`sensor-item-${sensor.id}`}
            onClick={() => onSensorClick(sensor)}
            style={{
              cursor: 'pointer', 
              backgroundColor: selectedSensor?.id === sensor.id ? '#e0e0e0' : 'white'
            }}
          >
            <strong>{sensor.name}</strong> - {sensor.location}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default SensorList;
