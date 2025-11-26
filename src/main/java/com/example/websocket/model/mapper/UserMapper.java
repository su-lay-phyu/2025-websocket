package com.example.websocket.model.mapper;

import com.example.websocket.model.dtos.UserDTO;
import com.example.websocket.model.entities.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDTO toDto(User user)
    {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        return dto;
    }
}
