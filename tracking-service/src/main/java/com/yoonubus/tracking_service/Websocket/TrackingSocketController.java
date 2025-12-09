package com.yoonubus.tracking_service.Websocket;

import com.yoonubus.tracking_service.dto.PositionCreateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class TrackingSocketController {

    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/location/update")
    public void updatePosition(PositionCreateRequest req) {
        // Ici tu peux aussi appeler le service pour sauvegarder si tu veux
        messagingTemplate.convertAndSend("/topic/positions", req);
    }
}
