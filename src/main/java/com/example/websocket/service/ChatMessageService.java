package com.example.websocket.service;

import com.example.websocket.model.entities.ChatMessage;
import com.example.websocket.model.entities.MessageStatus;
import com.example.websocket.model.requests.MessageStatusRequest;
import com.example.websocket.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ChatMessageService {
    private final ChatMessageRepository chatMessageRepository;

    public ChatMessage updateStatus(MessageStatusRequest request) {
        ChatMessage chatMessage=chatMessageRepository.findById(request.getMessageId()).orElseThrow();
        chatMessage.setStatus(request.getStatus());
        if(request.getStatus()== MessageStatus.DELIVERED)chatMessage.setDeliverAt(Instant.now());
        if(request.getStatus()== MessageStatus.READ)chatMessage.setReadAt(Instant.now());
        return chatMessageRepository.save(chatMessage);
    }
}
