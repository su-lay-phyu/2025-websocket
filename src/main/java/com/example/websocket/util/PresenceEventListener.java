package com.example.websocket.util;

import com.example.websocket.model.entities.OnlineStatus;
import com.example.websocket.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.security.Principal;
import java.time.Instant;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class PresenceEventListener {
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final UserRepository userRepository;

    @EventListener
    public void handleSessionConnected(SessionConnectedEvent event)
    {
        Principal p=event.getUser();
        if(p!=null)
        {
            userRepository.findByUsername(p.getName()).ifPresent(user -> {
                user.setOnlineStatus(OnlineStatus.ONLINE);
                user.setLastSeen(Instant.now());
                userRepository.save(user);
                simpMessagingTemplate.convertAndSend("/topic/presence", Map.of("user", user.getUsername(),"status","ONLINE"));
            });
        }
    }
    @EventListener
    public void handleSessionDisconnect(SessionDisconnectEvent event)
    {
        Principal p=event.getUser();
        if(p!=null)
        {
            userRepository.findByUsername(p.getName()).ifPresent(user -> {
                user.setOnlineStatus(OnlineStatus.OFFLINE);
                user.setLastSeen(Instant.now());
                userRepository.save(user);
                simpMessagingTemplate.convertAndSend("/topic/presence", Map.of("user", user.getUsername(),"status","OFFLINE"));
            });
        }
    }
}
