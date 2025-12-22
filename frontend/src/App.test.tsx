import { render, screen, waitFor } from '@testing-library/react';
import '@testing-library/jest-dom';
import App from './App';

beforeEach(() => {
  global.fetch = jest.fn();
});

afterEach(() => {
  jest.resetAllMocks();
});

test('fetches and displays sensors', async () => {
  (global.fetch as jest.Mock).mockResolvedValueOnce({
    json: async () => [
      { id: 1, name: 'test sensor 1', location: 'location 1' }
    ]
  });

  render(<App />);

  await waitFor(() => {
    expect(screen.getByText('test sensor 1')).toBeInTheDocument();
  });
});

test('shows loading state initially', () => {
  (global.fetch as jest.Mock).mockImplementation(() => new Promise(() => {}));

  render(<App />);

  expect(screen.getByText('Loading...')).toBeInTheDocument();
});

test('shows error message on fetch failure', async () => {
  (global.fetch as jest.Mock).mockRejectedValueOnce(new Error('Network error'));

  render(<App />);

  await waitFor(() => {
    expect(screen.getByText(/Error: Network error/)).toBeInTheDocument();
  });
});
