package com.kafka.iot.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @Author: Hicham Mokaddem
 * @Date: 2024-12-15
 * @Version: 1.0
 * @Description: This class listens to messages from the Kafka topic and broadcasts them to WebSocket clients.
 */

@Service
public class KafkaMessageListener {

    private static final Logger log = LoggerFactory.getLogger(KafkaMessageListener.class);
    private final SimpMessagingTemplate messagingTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public KafkaMessageListener(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @KafkaListener(topics = "iotdata-processed", groupId = "iotGroup")
    public void listen(String message) {
        try {
            // Parse JSON message
            Map<String, Object> data = objectMapper.readValue(message, Map.class);
            System.out.println("Received message: " + data);

            // Send data to WebSocket clients
            messagingTemplate.convertAndSend("/topic/sensor-data", data);
        } catch (Exception e) {
            log.error("Error processing message: {}", message, e);
        }
    }
}