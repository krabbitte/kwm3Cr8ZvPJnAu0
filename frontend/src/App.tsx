import { useState, useEffect } from 'react';
import './App.css';
import SensorList from './SensorList';
import SensorReadings from './SensorReadings';
import AggregationQuery from './AggregationQuery';
import { Sensor, SensorReading } from './types';
import BACKEND_URL from './config';

function App() {
  const [sensors, setSensors] = useState<Sensor[]>([]);
  const [selectedSensor, setSelectedSensor] = useState<Sensor | null>(null);
  const [readings, setReadings] = useState<SensorReading[]>([]);
  const [loading, setLoading] = useState<boolean>(true);
  const [loadingReadings, setLoadingReadings] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    fetch(`${BACKEND_URL}/sensors`)
      .then(response => response.json())
      .then((data: unknown) => {
        setSensors(Array.isArray(data) ? data : []);
        setLoading(false);
      })
      .catch((err: Error) => {
        setError(err.message);
        setLoading(false);
      });
  }, []);

  const fetchReadings = (sensorId: number) => {
    setLoadingReadings(true);
    const endTime = new Date().toISOString();
    const startTime = new Date(Date.now() - 30 * 24 * 60 * 60 * 1000).toISOString();
    
    fetch(`${BACKEND_URL}/sensor-readings?sensorId=${sensorId}&startTime=${startTime}&endTime=${endTime}`)
      .then(response => response.json())
      .then((data: unknown) => {
        setReadings(Array.isArray(data) ? data : []);
        setLoadingReadings(false);
      })
      .catch((err: Error) => {
        setError(err.message);
        setLoadingReadings(false);
      });
  };

  const handleSensorClick = (sensor: Sensor) => {
    setSelectedSensor(sensor);
    fetchReadings(sensor.id);
  };

  if (loading) return <div style={{padding: '20px'}}>Loading...</div>;
  if (error) return <div style={{padding: '20px'}}>Error: {error}</div>;

  return (
    <div style={{padding: '20px'}}>
      <h1>Weather Report</h1>
      
      <SensorList 
        sensors={sensors} 
        selectedSensor={selectedSensor}
        onSensorClick={handleSensorClick}
      />

      <SensorReadings 
        sensor={selectedSensor}
        readings={readings}
        loading={loadingReadings}
      />

      <AggregationQuery sensors={sensors} />
    </div>
  );
}

export default App;
