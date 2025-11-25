package com.example.websocket.model.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessageDTO {
    private Long id;
    private String sender;
    private String recipient;
    private String content;
    private long timestamp;
    private String status;
}
