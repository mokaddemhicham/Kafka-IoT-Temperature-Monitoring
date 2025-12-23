package com.kafka.iot.config;

import org.apache.kafka.streams.StreamsConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.kafka.annotation.KafkaStreamsDefaultConfiguration;
import org.springframework.kafka.config.KafkaStreamsConfiguration;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: Hicham Mokaddem
 * @Date: 2024-12-18
 * @Version: 1.0
 * @Description: This class configures the Kafka Streams application.
 */

@Configuration
@EnableKafkaStreams
public class KafkaStreamsConfig {

    @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_CONFIG_BEAN_NAME)
    public KafkaStreamsConfiguration kStreamsConfig() {
        Map<String, Object> props = new HashMap<>();

        // Application ID for Kafka Streams
        props.put(StreamsConfig.APPLICATION_ID_CONFIG, "iot-data-streams");

        // Kafka brokers for the Streams application
        props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "192.168.8.152:9092,192.168.8.152:9093,192.168.8.152:9094");

        // Default SerDes for key and value
        props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, org.apache.kafka.common.serialization.Serdes.String().getClass());
        props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, org.apache.kafka.common.serialization.Serdes.String().getClass());

        // Optional: Additional configurations for fault tolerance and optimization
        props.put(StreamsConfig.NUM_STREAM_THREADS_CONFIG, 3); // Number of stream threads
        props.put(StreamsConfig.REPLICATION_FACTOR_CONFIG, 3); // Replication factor for state stores

        return new KafkaStreamsConfiguration(props);
    }
}
