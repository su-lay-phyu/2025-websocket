package com.example.websocket.controller;

import com.example.websocket.model.entities.ChatRoom;
import com.example.websocket.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/rooms")
public class RoomController {


    private final RoomService roomService;

    @GetMapping("/{id}")
    public ResponseEntity<?>getByRoomId(@PathVariable Long id)
    {
        ChatRoom  room =roomService.getById(id);
        return new ResponseEntity<>(room, HttpStatus.OK);
    }
}
