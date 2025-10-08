package com.example.websocket.model.entities;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;

@Builder
public record Message(String to,String message,String from) {
}
