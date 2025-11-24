package com.example.websocket.model.requests;

import com.example.websocket.model.entities.MessageStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageStatusRequest
{
    private Long messageId;
    private MessageStatus status;
}
