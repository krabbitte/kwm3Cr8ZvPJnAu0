# kwm3Cr8ZvPJnAu0
<p align="center">
  <img src="docs/images/weather-report.jpg" alt="Weather Report" width="50%">
</p>

## Setup

1. Copy the example environment file:
```bash
cp .env.example .env
```

2. (Optional) Edit `.env` to customize ports in case of conflict with other services

## Run

```bash
docker-compose up -d --build
```

Access the application:
- Frontend: http://localhost:3000 (or your custom `WEATHER_FRONTEND_PORT`)
- Backend API: http://localhost:8080 (or custom `WEATHER_BACKEND_PORT`)

<p align="center">
  <img src="docs/images/weather-report-dashboard.png" alt="Dashboard Screenshot" width="80%">
</p>

## API Examples

### Add a Sensor

```bash
curl -X POST http://localhost:8080/sensors \
  -H "Content-Type: application/json" \
  -d '{
    "name": "test sensor 1",
    "location": "location 1"
  }'
```

Response:
```json
{
  "id": 1,
  "name": "test sensor 1",
  "location": "location 1"
}
```

### Add a Sensor Reading

```bash
curl -X POST http://localhost:8080/sensor-readings \
  -H "Content-Type: application/json" \
  -d '{
    "sensorId": 1,
    "timestamp": "2025-12-22T10:30:00",
    "temperature": 22.5,
    "humidity": 65.0,
    "windSpeed": 12.3
  }'
```

Response:
```json
{
  "id": 10,
  "sensorId": 1,
  "timestamp": "2025-12-22T10:30:00",
  "temperature": 22.5,
  "humidity": 65.0,
  "windSpeed": 12.3
}
```

### Query Aggregated Metrics

```bash
curl -X POST http://localhost:8080/sensor-data/query \
  -H "Content-Type: application/json" \
  -d '{
    "sensorIds": [1, 2],
    "queries": [
      {
        "type": "TEMPERATURE",
        "statistic": "AVG"
      },
      {
        "type": "HUMIDITY",
        "statistic": "MAX"
      }
    ],
    "startTime": "2025-12-22T00:00:00",
    "endTime": "2025-12-22T23:59:59"
  }'
```

Response:
```json
{
  "metrics": {
    "TEMPERATURE_AVG": 21.8,
    "HUMIDITY_MAX": 78.5
  }
}
```

## Testing

### Running Tests Locally with ACT

ACT (https://github.com/nektos/act) allow GitHub Actions workflows to be run locally.

**Install ACT:**
```bash
# macOS
brew install act

# linux
curl https://raw.githubusercontent.com/nektos/act/master/install.sh | sudo bash
```

**Run Frontend Unit Tests:**
```bash
act -j unit-tests -W .github/workflows/frontend-unit.yml
```

**Run Backend Unit Tests:**
```bash
act -j unit-tests -W .github/workflows/backend-unit.yml
```

**Run Backend Integration Tests:**
```bash
act -j integration-tests -W .github/workflows/backend-integration.yml
```
