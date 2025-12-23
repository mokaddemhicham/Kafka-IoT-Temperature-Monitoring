# IoT Data Producer

Python-based Kafka producer that reads temperature and humidity data from a DHT22 sensor and publishes it to a Kafka topic.

## Description

This producer script continuously reads environmental data from a DHT22 sensor connected to a GPIO pin and sends the readings to a Kafka cluster. It's designed to run on Raspberry Pi or similar boards with GPIO capabilities.

## Hardware Requirements

- Raspberry Pi (or compatible board with GPIO)
- DHT22 Temperature and Humidity Sensor
- Connection: DHT22 data pin connected to GPIO4 (board.D4)

## Software Requirements

- Python 3.7 or higher
- Running Kafka cluster

## Installation

1. Install required Python packages:
```bash
pip install -r requirements.txt
```

2. Ensure your DHT22 sensor is properly connected to GPIO4

## Dependencies

- `adafruit-circuitpython-dht==4.0.2`: DHT22 sensor library
- `confluent-kafka==2.3.0`: Kafka producer client

## Configuration

Edit the following variables in `producer.py` if needed:

```python
KAFKA_BROKERS = '192.168.8.152:9092,192.168.8.152:9093,192.168.8.152:9094'
TOPIC = 'iotdata'
GPIO_PIN = board.D4  # GPIO4
```

## Usage

Run the producer:
```bash
python producer.py
```

The script will:
1. Initialize connection to the DHT22 sensor on GPIO4
2. Connect to the Kafka cluster
3. Read sensor data every second
4. Publish data to the `iotdata` topic in JSON format

## Data Format

The producer sends JSON-formatted messages:
```json
{
  "temperature": 25.5,
  "humidity": 60.2
}
```

## Features

- **Continuous Monitoring**: Reads sensor data every 1 second
- **Error Handling**: Gracefully handles sensor read errors
- **Multi-Broker Support**: Configured for redundancy with multiple Kafka brokers
- **Fault Tolerance**: Automatic retry on Kafka connection issues

## Troubleshooting

### Sensor Read Errors
- Ensure DHT22 is properly connected to GPIO4
- Check power supply to the sensor
- Verify GPIO permissions

### Kafka Connection Issues
- Verify Kafka brokers are running
- Check network connectivity to Kafka cluster
- Ensure topic `iotdata` exists or auto-creation is enabled

### Permission Errors
On Raspberry Pi, you may need to run with sudo:
```bash
sudo python producer.py
```

## Stopping the Producer

Press `Ctrl+C` to gracefully stop the producer. The script will properly close the sensor connection before exiting.
