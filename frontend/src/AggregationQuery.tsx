import { useState } from 'react';
import { Sensor } from './types';
import BACKEND_URL from './config';

interface AggregationQueryProps {
  sensors: Sensor[];
}

interface AggregationResult {
  metric: string;
  statistic: string;
  value: number;
}

interface MetricQuery {
  type: string;
  statistic: string;
}

function AggregationQuery({ sensors }: AggregationQueryProps) {
  const [selectedSensorIds, setSelectedSensorIds] = useState<number[]>([]);
  const [metricType, setMetricType] = useState<string>('TEMPERATURE');
  const [statistic, setStatistic] = useState<string>('AVG');
  const [metricQueries, setMetricQueries] = useState<MetricQuery[]>([]);
  const [startDate, setStartDate] = useState<string>('');
  const [endDate, setEndDate] = useState<string>('');
  const [results, setResults] = useState<AggregationResult[]>([]);
  const [loading, setLoading] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);

  const handleSensorToggle = (sensorId: number) => {
    setSelectedSensorIds(prev => 
      prev.includes(sensorId) 
        ? prev.filter(id => id !== sensorId)
        : [...prev, sensorId]
    );
  };

  const addMetricQuery = () => {
    setMetricQueries(prev => [...prev, { type: metricType, statistic }]);
  };

  const removeMetricQuery = (index: number) => {
    setMetricQueries(prev => prev.filter((_, i) => i !== index));
  };

  const handleQuery = async () => {
    if (selectedSensorIds.length === 0) {
      setError('Please select at least one sensor');
      return;
    }

    if (metricQueries.length === 0) {
      setError('Please add at least one metric query');
      return;
    }

    setLoading(true);
    setError(null);

    const defaultEndDate = new Date().toISOString().slice(0, -5);
    const defaultStartDate = new Date(Date.now() - 30 * 24 * 60 * 60 * 1000).toISOString().slice(0, -5);

    const requestBody: any = {
      sensorIds: selectedSensorIds,
      metrics: metricQueries
    };

    if (startDate) {
      requestBody.startDate = startDate;
    } else {
      requestBody.startDate = defaultStartDate;
    }

    if (endDate) {
      requestBody.endDate = endDate;
    } else {
      requestBody.endDate = defaultEndDate;
    }

    try {
      const response = await fetch(`${BACKEND_URL}/sensor-data/query`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(requestBody)
      });

      if (!response.ok) throw new Error(`HTTP ${response.status}`);

      const data = await response.json();
      const resultsArray: AggregationResult[] = [];
      
      if (data.results && Array.isArray(data.results)) {
        data.results.forEach((result: any) => {
          if (result.metrics) {
            Object.entries(result.metrics).forEach(([key, value]) => {
              const [metric, stat] = key.split('_');
              resultsArray.push({
                metric: metric,
                statistic: stat,
                value: value as number
              });
            });
          }
        });
      }
      
      setResults(resultsArray);
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Query failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ marginTop: '30px', border: '1px solid #ccc', padding: '15px' }}>
      <h2>Aggregate Metrics</h2>
      
      <div style={{ marginBottom: '15px' }}>
        <label><strong>Select Sensors:</strong></label>
        <div style={{ marginTop: '5px' }}>
          {sensors.map(sensor => (
            <label key={sensor.id} style={{ display: 'block', marginBottom: '3px' }}>
              <input
                type="checkbox"
                checked={selectedSensorIds.includes(sensor.id)}
                onChange={() => handleSensorToggle(sensor.id)}
              />
              {' '}{sensor.name}
            </label>
          ))}
        </div>
      </div>

      <div style={{ marginBottom: '15px', border: '1px solid #ddd', padding: '10px' }}>
        <strong>Add Metric Query:</strong>
        <div style={{ marginTop: '10px' }}>
          <label>Metric: </label>
          <select value={metricType} onChange={(e) => setMetricType(e.target.value)}>
            <option value="TEMPERATURE">Temperature</option>
            <option value="HUMIDITY">Humidity</option>
            <option value="WIND_SPEED">Wind Speed</option>
          </select>
          {' '}
          <label>Statistic: </label>
          <select value={statistic} onChange={(e) => setStatistic(e.target.value)}>
            <option value="AVG">Average</option>
            <option value="MIN">Minimum</option>
            <option value="MAX">Maximum</option>
            <option value="SUM">Sum</option>
          </select>
          {' '}
          <button onClick={addMetricQuery}>Add</button>
        </div>

        {metricQueries.length > 0 && (
          <div style={{ marginTop: '10px' }}>
            <strong>Selected queries:</strong>
            <ul>
              {metricQueries.map((query, idx) => (
                <li key={idx}>
                  {query.type} - {query.statistic}
                  {' '}
                  <button onClick={() => removeMetricQuery(idx)} style={{ fontSize: '12px' }}>
                    Remove
                  </button>
                </li>
              ))}
            </ul>
          </div>
        )}
      </div>

      <div style={{ marginBottom: '15px' }}>
        <div style={{ marginBottom: '5px' }}>
          <label>Start Date (optional): </label>
          <input
            type="datetime-local"
            value={startDate}
            onChange={(e) => setStartDate(e.target.value)}
          />
        </div>
        <div>
          <label>End Date (optional): </label>
          <input
            type="datetime-local"
            value={endDate}
            onChange={(e) => setEndDate(e.target.value)}
          />
        </div>
        <small style={{ color: '#666' }}>Leave blank to use default (last 30 days)</small>
      </div>

      <button 
        onClick={handleQuery} 
        disabled={loading || selectedSensorIds.length === 0 || metricQueries.length === 0}
      >
        {loading ? 'Loading...' : 'Query'}
      </button>

      {error && <div style={{ color: 'red', marginTop: '10px' }}>{error}</div>}

      {results.length > 0 && (
        <div style={{ marginTop: '15px' }}>
          <h3>Results:</h3>
          <ul>
            {results.map((result, idx) => (
              <li key={idx}>
                <strong>{result.metric}</strong> ({result.statistic}): {result.value?.toFixed(2) ?? 'N/A'}
              </li>
            ))}
          </ul>
        </div>
      )}
    </div>
  );
}

export default AggregationQuery;
