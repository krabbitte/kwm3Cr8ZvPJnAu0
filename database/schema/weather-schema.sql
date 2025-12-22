CREATE TABLE IF NOT EXISTS sensors (
    sensor_id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    location VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS sensor_readings (
    id SERIAL PRIMARY KEY,
    sensor_id INTEGER NOT NULL REFERENCES sensors(sensor_id) ON DELETE CASCADE,
    timestamp TIMESTAMP NOT NULL,
    temperature DECIMAL(5,2),
    humidity DECIMAL(5,2),
    wind_speed DECIMAL(5,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO sensors (name, location) VALUES 
('test sensor 1', 'location 1'),
('test sensor 2', 'location 2'),
('test sensor 3', 'location 3');

INSERT INTO sensor_readings (sensor_id, timestamp, temperature, humidity, wind_speed) VALUES
(1, NOW() - INTERVAL '1 hour', 22.5, 65.0, 3.2),
(1, NOW() - INTERVAL '2 hours', 23.1, 63.5, 3.5),
(1, NOW() - INTERVAL '3 hours', 24.0, 62.0, 4.1),
(2, NOW() - INTERVAL '1 hour', 21.0, 45.0, 0.0),
(2, NOW() - INTERVAL '2 hours', 21.2, 46.5, 0.0),
(2, NOW() - INTERVAL '3 hours', 21.5, 47.0, 0.0),
(3, NOW() - INTERVAL '1 hour', 25.5, 58.0, 5.2),
(3, NOW() - INTERVAL '2 hours', 26.0, 56.5, 5.5),
(3, NOW() - INTERVAL '3 hours', 26.8, 55.0, 6.0);
