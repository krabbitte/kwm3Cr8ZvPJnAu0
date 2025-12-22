import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';
import SensorReadings from './SensorReadings';
import { Sensor, SensorReading } from './types';

const mockSensor: Sensor = {
  id: 1,
  name: 'test sensor 1',
  location: 'location 1'
};

const mockReadings: SensorReading[] = [
  {
    id: 1,
    sensorId: 1,
    timestamp: '2025-12-22T10:00:00Z',
    temperature: 22.5,
    humidity: 65.0,
    windSpeed: 3.2
  }
];

test('renders readings for selected sensor', () => {
  render(<SensorReadings sensor={mockSensor} readings={mockReadings} loading={false} />);
  
  expect(screen.getByText('Readings for test sensor 1')).toBeInTheDocument();
  expect(screen.getByText(/22.5°C/)).toBeInTheDocument();
  expect(screen.getByText(/65%/)).toBeInTheDocument();
  expect(screen.getByText(/3.2 m\/s/)).toBeInTheDocument();
});

test('shows loading state', () => {
  render(<SensorReadings sensor={mockSensor} readings={[]} loading={true} />);
  
  expect(screen.getByText('Loading readings...')).toBeInTheDocument();
});

test('shows no readings message when empty', () => {
  render(<SensorReadings sensor={mockSensor} readings={[]} loading={false} />);
  
  expect(screen.getByText('No readings found')).toBeInTheDocument();
});

test('renders nothing when no sensor selected', () => {
  const { container } = render(<SensorReadings sensor={null} readings={[]} loading={false} />);
  
  expect(container.firstChild).toBeNull();
});
