import { render, screen, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom';
import AggregationQuery from './AggregationQuery';
import { Sensor } from './types';

const mockSensors: Sensor[] = [
  { id: 1, name: 'test sensor 1', location: 'location 1' },
  { id: 2, name: 'test sensor 2', location: 'location 2' }
];

test('renders aggregation query form', () => {
  render(<AggregationQuery sensors={mockSensors} />);
  
  expect(screen.getByText('Aggregate Metrics')).toBeInTheDocument();
  expect(screen.getByText('test sensor 1')).toBeInTheDocument();
  expect(screen.getByText('test sensor 2')).toBeInTheDocument();
});

test('adds metric query when add button clicked', () => {
  render(<AggregationQuery sensors={mockSensors} />);
  
  const addButton = screen.getByText('Add');
  fireEvent.click(addButton);
  
  expect(screen.getByText('Selected queries:')).toBeInTheDocument();
  expect(screen.getByText(/TEMPERATURE.*AVG/)).toBeInTheDocument();
});

test('removes metric query when remove button clicked', () => {
  render(<AggregationQuery sensors={mockSensors} />);
  
  const addButton = screen.getByText('Add');
  fireEvent.click(addButton);
  
  const removeButton = screen.getByText('Remove');
  fireEvent.click(removeButton);
  
  expect(screen.queryByText('Selected queries:')).not.toBeInTheDocument();
});
