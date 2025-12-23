import time
import board
import adafruit_dht
from confluent_kafka import Producer

# Configuration du capteur DHT22
dhtDevice = adafruit_dht.DHT22(board.D4)  # GPIO4 correspond à board.D4

# Configuration Kafka
KAFKA_BROKERS = '192.168.8.152:9092,192.168.8.152:9093,192.168.8.152:9094'  # Multiple brokers for redundancy
TOPIC = 'iotdata'

# Initialiser le producteur Kafka
producer = Producer({'bootstrap.servers': KAFKA_BROKERS})

def send_to_kafka(temperature, humidity):
    """Envoie les données de température et d'humidité à Kafka."""
    data = f'{{"temperature": {temperature}, "humidity": {humidity}}}'
    try:
        producer.produce(TOPIC, data.encode('utf-8'))
        producer.flush()
        print(f"Data sent to Kafka: {data}")
    except Exception as e:
        print(f"Failed to send data to Kafka: {e}")

try:
    while True:
        try:
            # Lire la température et l'humidité depuis le capteur DHT22
            temperature = dhtDevice.temperature
            humidity = dhtDevice.humidity

            if humidity is not None and temperature is not None:
                print(f"Temperature: {temperature:.2f}°C, Humidity: {humidity:.2f}%")
                send_to_kafka(temperature, humidity)
            else:
                print("Failed to retrieve data from sensor.")

        except RuntimeError as error:
            # Gestion des erreurs de lecture du capteur
            print(f"Error reading sensor: {error}")

        # Attente de 5 secondes avant la prochaine lecture
        time.sleep(1)

except KeyboardInterrupt:
    print("Script stopped by the user.")
finally:
    dhtDevice.exit()