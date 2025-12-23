# IoT Kafka Consumer - Spring Boot Application

Spring Boot application that consumes IoT sensor data from Kafka, processes it using Kafka Streams, and provides real-time visualization through WebSocket connections.

## Description

This consumer application receives temperature and humidity data from the Kafka topic `iotdata`, processes it using Kafka Streams for analytics, and streams the results to web clients in real-time via WebSocket. It includes a web dashboard for monitoring sensor data.

## Technology Stack

- **Spring Boot 3.4.0**: Application framework
- **Spring Kafka**: Kafka integration
- **Kafka Streams**: Stream processing
- **WebSocket**: Real-time communication
- **Spring Web**: REST API endpoints
- **Java 17**: Programming language

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Running Kafka cluster
- Producer application sending data to `iotdata` topic

## Installation

### Using Maven Wrapper (Recommended)

```bash
./mvnw clean install
```

### Using System Maven

```bash
mvn clean install
```

## Configuration

Application settings are in [src/main/resources/application.yml](src/main/resources/application.yml):

```yaml
spring:
  kafka:
    consumer:
      bootstrap-servers: 192.168.8.152:9092,192.168.8.152:9093,192.168.8.152:9094
      group-id: iotGroup
    streams:
      application-id: iot-data-streams

server:
  port: 8080
```

### Key Configuration Parameters

- **Bootstrap Servers**: Kafka broker addresses
- **Consumer Group ID**: `iotGroup`
- **Streams Application ID**: `iot-data-streams`
- **Server Port**: 8080 (web dashboard)
- **Auto Offset Reset**: earliest

## Running the Application

### Development Mode

```bash
./mvnw spring-boot:run
```

### Production Mode

```bash
./mvnw clean package
java -jar target/iot-0.0.1-SNAPSHOT.jar
```

## Project Structure

```
src/
├── main/
│   ├── java/com/kafka/iot/
│   │   ├── IotApplication.java              # Main application class
│   │   ├── config/
│   │   │   ├── KafkaStreamsConfig.java      # Kafka Streams configuration
│   │   │   └── WebSocketConfig.java         # WebSocket configuration
│   │   ├── controller/
│   │   │   └── WebSocketController.java     # WebSocket message handler
│   │   └── service/
│   │       ├── KafkaMessageListener.java    # Kafka consumer listener
│   │       └── TemperatureStreamProcessor.java  # Stream processing logic
│   └── resources/
│       ├── application.yml                  # Application configuration
│       └── static/
│           └── index.html                   # Web dashboard UI
└── test/
    └── java/com/kafka/iot/
        └── IotApplicationTests.java         # Unit tests
```

## Features

### 1. Kafka Consumer
- Consumes messages from `iotdata` topic
- Processes temperature and humidity data
- Consumer group: `iotGroup`

### 2. Kafka Streams Processing
- Real-time stream analytics
- Temperature aggregation and filtering
- Window-based computations

### 3. WebSocket Server
- Real-time data streaming to connected clients
- Bidirectional communication support
- Automatic reconnection handling

### 4. Web Dashboard
- Real-time data visualization
- Interactive charts and graphs
- Accessible at `http://localhost:8080`

## API Endpoints

### WebSocket
- **Endpoint**: `/ws`
- **Description**: WebSocket connection for real-time data streaming

### HTTP (if configured)
- **Base URL**: `http://localhost:8080`
- **Static Content**: Served from `/static` directory

## Usage

1. **Start the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

2. **Access the dashboard**:
   Open browser to `http://localhost:8080`

3. **View real-time data**:
   The dashboard will automatically connect via WebSocket and display incoming sensor data

## Monitoring

### Application Health
The application logs provide insight into:
- Kafka consumer status
- Stream processing metrics
- WebSocket connections
- Error and exception tracking

### Kafka Consumer Groups
Check consumer group status:
```bash
kafka-consumer-groups.sh --bootstrap-server 192.168.8.152:9092 \
  --describe --group iotGroup
```

## Troubleshooting

### Cannot Connect to Kafka
- Verify Kafka brokers are running
- Check bootstrap-servers configuration
- Ensure network connectivity to Kafka cluster

### WebSocket Connection Failed
- Verify application is running on port 8080
- Check for port conflicts
- Review WebSocket configuration in browser console

### No Data Appearing
- Ensure producer is running and sending data
- Verify topic name matches (`iotdata`)
- Check consumer group offset position

### Build Errors
```bash
./mvnw clean install -U
```

## Development

### Run Tests
```bash
./mvnw test
```

### Build Docker Image (Optional)
```bash
./mvnw spring-boot:build-image
```

## Configuration Customization

To change Kafka brokers, edit `application.yml`:
```yaml
spring:
  kafka:
    consumer:
      bootstrap-servers: your-broker-1:9092,your-broker-2:9092
```

To change server port:
```yaml
server:
  port: 8081
```

## License

Educational project for IoT and Kafka demonstration.

## Authors

Hicham Mokaddem
