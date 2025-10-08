package com.example.websocket.model.responses;

import lombok.Builder;

@Builder
public record AuthResponse(String token, String username) {
}
