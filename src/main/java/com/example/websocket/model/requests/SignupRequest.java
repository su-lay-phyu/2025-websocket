package com.example.websocket.model.requests;

import lombok.Data;

@Data
public class SignupRequest {
    private String username;
    private String password;
}
