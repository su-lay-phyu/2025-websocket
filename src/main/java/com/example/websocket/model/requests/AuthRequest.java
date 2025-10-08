package com.example.websocket.model.requests;

import lombok.Builder;


public record AuthRequest(String username,String password) {
}
