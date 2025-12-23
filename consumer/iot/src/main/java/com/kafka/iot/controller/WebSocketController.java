package com.kafka.iot.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

/**
 * @Author: Hicham Mokaddem
 * @Date: 2024-12-15
 * @Version: 1.0
 * @Description: This class is a controller that listens to messages from the WebSocket client and broadcasts them to all WebSocket clients.
 */

@Controller
public class WebSocketController {

    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public String sendMessage(String message) {
        return message;
    }
}
