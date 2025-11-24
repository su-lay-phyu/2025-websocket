package com.example.websocket.model.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name="notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name="chat_message_id")
    private ChatMessage chatMessage;
    @Enumerated(EnumType.STRING)
    private NotificationType notificationType;
    private String content;
    private boolean delivered;
    private Instant createdAt;

}
