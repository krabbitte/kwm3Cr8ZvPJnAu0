export interface Sensor {
  id: number;
  name: string;
  location: string;
  createdAt?: string;
}

export interface SensorReading {
  id: number;
  sensorId: number;
  timestamp: string;
  temperature: number;
  humidity: number;
  windSpeed: number;
  createdAt?: string;
}
