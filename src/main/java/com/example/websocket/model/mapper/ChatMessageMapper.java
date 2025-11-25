package com.example.websocket.model.mapper;

import com.example.websocket.model.dtos.ChatMessageDTO;
import com.example.websocket.model.entities.ChatMessage;
import org.springframework.stereotype.Component;

@Component
public class ChatMessageMapper {

    public ChatMessageDTO toDTO(ChatMessage message)
    {
        return new ChatMessageDTO(
                message.getId(),
                message.getSender().getUsername(),
                message.getRecipient().getUsername(),
                message.getContent(),
                message.getTimestamp().getTime(),
                message.getStatus().name()
        );
    }
}
