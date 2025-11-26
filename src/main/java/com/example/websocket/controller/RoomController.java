package com.example.websocket.controller;

import com.example.websocket.model.dtos.ChatMessageDTO;
import com.example.websocket.model.entities.ChatRoom;
import com.example.websocket.service.ChatService;
import com.example.websocket.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/rooms")
public class RoomController {


    private final RoomService roomService;
    private final ChatService chatService;

    @GetMapping
    public List<ChatRoom> getUserRooms(Principal principal) {
        String username = principal.getName();
        return roomService.getRoomsForUser(username);
    }
    @GetMapping("/between")
    public ResponseEntity<ChatRoom> getRoomBetween(@RequestParam String user, Principal currentUser) {
        ChatRoom room = chatService.getOrCreateRoomBetween(currentUser.getName(), user);
        return new ResponseEntity<>(room, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getByRoomId(@PathVariable Long id) {
        ChatRoom room = roomService.getById(id);
        return new ResponseEntity<>(room, HttpStatus.OK);
    }
    @GetMapping("/{roomId}/messages")
    public List<ChatMessageDTO> getMessagesByRoom(@PathVariable Long roomId) {
        return chatService.getMessagesByRoom(roomId);
    }
}
