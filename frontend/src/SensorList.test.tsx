import { render, screen, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom';
import SensorList from './SensorList';
import { Sensor } from './types';

const mockSensors: Sensor[] = [
  { id: 1, name: 'test sensor 1', location: 'location 1' },
  { id: 2, name: 'test sensor 2', location: 'location 2' }
];

test('renders sensor list', () => {
  const mockClick = jest.fn();
  render(<SensorList sensors={mockSensors} selectedSensor={null} onSensorClick={mockClick} />);
  
  expect(screen.getByText('test sensor 1')).toBeInTheDocument();
  expect(screen.getByText('test sensor 2')).toBeInTheDocument();
});

test('calls onSensorClick when sensor is clicked', () => {
  const mockClick = jest.fn();
  render(<SensorList sensors={mockSensors} selectedSensor={null} onSensorClick={mockClick} />);
  
  fireEvent.click(screen.getByText('test sensor 1'));
  expect(mockClick).toHaveBeenCalledWith(mockSensors[0]);
});

test('shows no sensors message when empty', () => {
  const mockClick = jest.fn();
  render(<SensorList sensors={[]} selectedSensor={null} onSensorClick={mockClick} />);
  
  expect(screen.getByText('No sensors found')).toBeInTheDocument();
});
