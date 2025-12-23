# Kafka IoT Project

This project demonstrates a complete IoT data pipeline using Apache Kafka, consisting of a Python-based producer that reads data from DHT22 temperature/humidity sensors and a Spring Boot consumer that processes and visualizes the data in real-time through WebSocket connections.

## Project Structure

```
.
├── producer/          # Python-based IoT data producer
│   ├── producer.py    # Main producer script (DHT22 sensor reader)
│   └── requirements.txt
└── consumer/          # Spring Boot Kafka consumer
    └── iot/           # IoT consumer application
```

## Architecture Overview

- **Producer (Python)**: Reads temperature and humidity data from DHT22 sensor and publishes to Kafka topic `iotdata`
- **Consumer (Spring Boot)**: Consumes data from Kafka, processes it using Kafka Streams, and streams to web clients via WebSocket
- **Kafka Cluster**: Multi-broker setup for high availability (brokers on ports 9092, 9093, 9094)

## Prerequisites

- **Kafka Cluster**: Running on `192.168.8.152:9092,9093,9094`
- **Java**: JDK 17 or higher
- **Python**: 3.7 or higher
- **Maven**: 3.6 or higher
- **Hardware**: Raspberry Pi or compatible board with DHT22 sensor (for producer)

## Quick Start

### 1. Start Kafka Cluster

Ensure your Kafka cluster is running with at least one broker available at the configured addresses.

### 2. Start Producer

```bash
cd producer
pip install -r requirements.txt
python producer.py
```

### 3. Start Consumer

```bash
cd consumer/iot
./mvnw spring-boot:run
```

### 4. Access Dashboard

Open your browser and navigate to:
```
http://localhost:8080
```

## Features

- **Real-time Data Collection**: Continuous monitoring of temperature and humidity
- **Stream Processing**: Kafka Streams for data transformation and aggregation
- **Live Dashboard**: WebSocket-based real-time data visualization
- **High Availability**: Multi-broker Kafka configuration for fault tolerance
- **RESTful API**: Spring Boot REST endpoints for data access

## Configuration

### Kafka Brokers
Both producer and consumer are configured to connect to:
- `192.168.8.152:9092`
- `192.168.8.152:9093`
- `192.168.8.152:9094`

### Kafka Topic
- **Topic Name**: `iotdata`
- **Data Format**: JSON (`{"temperature": <value>, "humidity": <value>}`)

## Technology Stack

- **Apache Kafka**: Message broker for streaming data
- **Spring Boot 3.4.0**: Consumer application framework
- **Kafka Streams**: Stream processing
- **WebSocket**: Real-time client communication
- **Python 3**: Producer implementation
- **Adafruit DHT Library**: Sensor integration

## Authors

Hicham Mokaddem

## License

This project is for educational purposes.
