package com.example.websocket.controller;

import com.example.websocket.model.dtos.ChatMessageDTO;
import com.example.websocket.model.entities.ChatMessage;
import com.example.websocket.model.entities.User;
import com.example.websocket.model.requests.ChatMessageRequest;
import com.example.websocket.model.requests.MessageStatusRequest;
import com.example.websocket.service.ChatMessageService;
import com.example.websocket.service.ChatService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.nio.file.attribute.UserPrincipal;
import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ChatController {
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final ChatService chatService;
    private final ChatMessageService chatMessageService;

    @MessageMapping("/chat.private")
    public void privateMessage(@Payload ChatMessageRequest request, Principal userPrincipal)
    {
        String sender=userPrincipal.getName();
        System.out.println("sender:"+sender);
        System.out.println("recipient:"+request.getRecipient());
        System.out.println("message "+request.getContent());
        ChatMessageDTO chatMessage=chatService.createMessage(request,sender);
        simpMessagingTemplate.convertAndSendToUser(request.getRecipient(),"/queue/messages",chatMessage);
    }

//    @MessageMapping("/chat.private")
//    public void privateMessage(@Payload ChatMessageRequest request,
//                           SimpMessageHeaderAccessor headerAccessor)
//    {
//        String sender = headerAccessor.getUser().getName();
//        ChatMessage chatMessage = chatService.createMessage(request, sender);
//        simpMessagingTemplate.convertAndSendToUser(
//                request.getRecipient(), "/queue/messages", chatMessage
//        );
//    }

    @MessageMapping("/chat.status")
    public void updateStatus(@Payload MessageStatusRequest request)
    {
        ChatMessage chatMessage=chatMessageService.updateStatus(request);
        simpMessagingTemplate.convertAndSendToUser(chatMessage.getSender().getUsername(),"/queue/status",request);
    }
    @GetMapping("/rooms/{roomId}/messages")
    public List<ChatMessageDTO> getMessages(@PathVariable Long roomId) {
        return chatService.getMessagesByRoom(roomId);
    }
}
