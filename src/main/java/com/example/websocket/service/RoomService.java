package com.example.websocket.service;

import com.example.websocket.model.entities.ChatRoom;
import com.example.websocket.model.entities.User;
import com.example.websocket.model.exceptions.BadRequestException;
import com.example.websocket.repository.ChatRoomRepository;
import com.example.websocket.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final ChatRoomRepository roomRepository;
    private final UserRepository userRepository;

    public ChatRoom getById(Long id)
    {
        return roomRepository.findById(id).orElseThrow(()->new BadRequestException("Room not found"));
    }

    public List<ChatRoom> getRoomsForUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("User not found"));
        return roomRepository.findByUser(user.getId());
    }
}
