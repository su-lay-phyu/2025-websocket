package com.example.websocket.service;

import com.example.websocket.model.entities.ChatMessage;
import com.example.websocket.model.entities.ChatRoom;
import com.example.websocket.model.entities.Message;
import com.example.websocket.model.entities.User;
import com.example.websocket.model.exceptions.BadRequestException;
import com.example.websocket.model.requests.ChatMessageRequest;
import com.example.websocket.repository.ChatMessageRepository;
import com.example.websocket.repository.ChatRoomRepository;
import com.example.websocket.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final ChatRoomRepository chatRoomRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;


    public ChatMessage createMessage(ChatMessageRequest request, String name) {
        User sender=userRepository.findByUsername(name).orElseThrow(()->new BadRequestException("Sender not Found"));
        User recipient=userRepository.findByUsername(request.getRecipient()).orElseThrow(()->new BadRequestException("Recipient not found"));
        ChatRoom chatRoom=chatRoomRepository.findBetween(sender.getId(),recipient.getId())
                .orElseGet(()->{
                    ChatRoom c=new ChatRoom();
                    c.setUser1(sender);
                    c.setUser2(recipient);
                    return chatRoomRepository.save(c);
                });
        ChatMessage message=new ChatMessage();
        message.setRoom(chatRoom);
        message.setContent(request.getContent());
        message=chatMessageRepository.save(message);

        chatRoom.setLastMessage(message);
        chatRoomRepository.save(chatRoom);
        return message;
    }
}
