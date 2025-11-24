package com.example.websocket.controller;

import com.example.websocket.model.entities.ChatMessage;
import com.example.websocket.model.entities.User;
import com.example.websocket.model.requests.ChatMessageRequest;
import com.example.websocket.model.requests.MessageStatusRequest;
import com.example.websocket.service.ChatMessageService;
import com.example.websocket.service.ChatService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.nio.file.attribute.UserPrincipal;

@RequiredArgsConstructor
public class ChatController {
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final ChatService chatService;
    private final ChatMessageService chatMessageService;

    @MessageMapping("/chat.private")
    public void privateMessage(@Payload ChatMessageRequest request, UserPrincipal userPrincipal)
    {
        String sender=userPrincipal.getName();
        ChatMessage chatMessage=chatService.createMessage(request,sender);
        simpMessagingTemplate.convertAndSendToUser(request.getRecipient(),"/queue/messages",chatMessage);
    }
    @MessageMapping("/chat.status")
    public void updateStatus(@Payload MessageStatusRequest request)
    {
        ChatMessage chatMessage=chatMessageService.updateStatus(request);
        simpMessagingTemplate.convertAndSendToUser(chatMessage.getSender().getUsername(),"/queue/status",request);
    }
}
