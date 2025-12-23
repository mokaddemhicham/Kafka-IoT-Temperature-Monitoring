package com.kafka.iot.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.KStream;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class TemperatureStreamProcessor {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Bean
    public KStream<String, String> processTemperature(StreamsBuilder streamsBuilder) {
        KStream<String, String> stream = streamsBuilder.stream("iotdata");

        stream.mapValues(value -> {
            try {
                // Check if the message is valid JSON before processing
                if (isValidJson(value)) {
                    // Convert the message JSON to a Map
                    Map<String, Object> data = objectMapper.readValue(value, Map.class);

                    // Check if temperature is present
                    if (data.containsKey("temperature")) {
                        double tempCelsius = Double.parseDouble(data.get("temperature").toString());
                        double tempFahrenheit = (tempCelsius * 9 / 5) + 32;

                        // Add Fahrenheit temperature to the map
                        data.put("temperatureF", Math.round(tempFahrenheit * 100.0) / 100.0);
                    }

                    // Convert the map back to a JSON string
                    return objectMapper.writeValueAsString(data);
                } else {
                    System.err.println("Invalid JSON message: " + value);
                    return value; // Return the original value if it's not valid JSON
                }
            } catch (Exception e) {
                System.err.println("Error processing message: " + value);
                return value; // Return the original value if processing fails
            }
        }).to("iotdata-processed"); // Write to the output topic

        return stream;
    }

    // Utility method to check if a string is valid JSON
    private boolean isValidJson(String message) {
        try {
            objectMapper.readTree(message);
            return true;
        } catch (JsonProcessingException e) {
            return false;
        }
    }
}
