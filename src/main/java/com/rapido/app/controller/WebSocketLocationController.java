package com.rapido.app.controller;


import com.rapido.app.dto.LiveLocationMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class WebSocketLocationController {

    @MessageMapping("/location.update")
    @SendTo("/topic/live-location")
    public LiveLocationMessage updateLocation(LiveLocationMessage location) {
        return location; // broadcasts to all subscribers
    }
}
