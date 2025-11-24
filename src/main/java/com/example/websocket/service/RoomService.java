package com.example.websocket.service;

import com.example.websocket.model.entities.ChatRoom;
import com.example.websocket.model.exceptions.BadRequestException;
import com.example.websocket.repository.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final ChatRoomRepository roomRepository;

    public ChatRoom getById(Long id)
    {
        return roomRepository.findById(id).orElseThrow(()->new BadRequestException("Room not found"));
    }
}
