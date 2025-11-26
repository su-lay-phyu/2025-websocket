package com.example.websocket.service;

import com.example.websocket.model.dtos.ChatMessageDTO;
import com.example.websocket.model.entities.*;
import com.example.websocket.model.exceptions.BadRequestException;
import com.example.websocket.model.mapper.ChatMessageMapper;
import com.example.websocket.model.requests.ChatMessageRequest;
import com.example.websocket.repository.ChatMessageRepository;
import com.example.websocket.repository.ChatRoomRepository;
import com.example.websocket.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final ChatRoomRepository chatRoomRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;
    private final ChatMessageMapper chatMessageMapper;


    @Transactional
    public ChatMessageDTO createMessage(ChatMessageRequest request, String name) {
        User sender = userRepository.findByUsername(name)
                .orElseThrow(() -> new BadRequestException("Sender not Found"));
        User recipient = userRepository.findByUsername(request.getRecipient())
                .orElseThrow(() -> new BadRequestException("Recipient not found"));

        ChatRoom chatRoom = chatRoomRepository.findBetween(sender.getId(), recipient.getId())
                .orElseGet(() -> {
                    ChatRoom c = new ChatRoom();
                    c.setUser1(sender);
                    c.setUser2(recipient);
                    return chatRoomRepository.save(c);
                });

        ChatMessage message = new ChatMessage();
        message.setRoom(chatRoom);
        message.setSender(sender);
        message.setRecipient(recipient);
        message.setContent(request.getContent());
        message.setTimestamp(Timestamp.from(Instant.now()));
        message.setStatus(MessageStatus.SENT);

        message = chatMessageRepository.save(message);

        chatRoom.setLastMessage(message);
        chatRoomRepository.save(chatRoom);

        return chatMessageMapper.toDTO(message);
    }
    public List<ChatMessageDTO> getMessagesByRoom(Long roomId) {
        List<ChatMessage>messages=chatMessageRepository.findByRoom(roomId);
        return messages.stream().map(chatMessageMapper::toDTO).collect(Collectors.toList());
    }
    public List<ChatMessage> getChatHistory(Long roomId, String  senderName, String recipientName) {
        ChatRoom room=chatRoomRepository.findById(roomId).orElseThrow(()->new BadRequestException("Room not found"));
        User sender = userRepository.findByUsername(senderName)
                .orElseThrow(() -> new BadRequestException("Sender not Found"));
        User recipient = userRepository.findByUsername(recipientName)
                .orElseThrow(() -> new BadRequestException("Recipient not found"));
        return chatMessageRepository.findChatHistory(room, sender, recipient);
    }

    @Transactional
    public ChatRoom getOrCreateRoomBetween(String senderName, String recipientName) {
        // Find sender and recipient users
        User sender = userRepository.findByUsername(senderName)
                .orElseThrow(() -> new BadRequestException("Sender not found"));
        User recipient = userRepository.findByUsername(recipientName)
                .orElseThrow(() -> new BadRequestException("Recipient not found"));

        // Try to find an existing chat room between them
        return chatRoomRepository.findBetween(sender.getId(), recipient.getId())
                .orElseGet(() -> {
                    // If none exists, create a new one
                    ChatRoom chatRoom = new ChatRoom();
                    chatRoom.setUser1(sender);
                    chatRoom.setUser2(recipient);
                    return chatRoomRepository.save(chatRoom);
                });
    }

}
