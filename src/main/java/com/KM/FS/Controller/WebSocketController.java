package com.KM.FS.Controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {

    @MessageMapping("/order")
    @SendTo("/topic/orders")
    public String sendOrder(String message) {
        return message;
    }
}