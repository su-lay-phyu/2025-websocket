package com.example.websocket.controller;

import com.example.websocket.model.entities.Message;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
@Slf4j
public class MessageController {
    private final SimpMessagingTemplate simpMessagingTemplate;
    @MessageMapping("/chat")
    public void processMessage(Message message, Principal principal) {
        String sender = principal.getName(); // <- comes from JWT
        Message chatMessage = Message.builder()
                .from(sender)
                .to(message.to())
                .message(message.message())
                .build();

        simpMessagingTemplate.convertAndSendToUser(
                chatMessage.to(),              // recipient username
                "/queue/messages",             // destination
                chatMessage
        );
    }

}
