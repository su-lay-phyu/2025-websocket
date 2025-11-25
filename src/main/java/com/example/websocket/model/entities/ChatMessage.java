package com.example.websocket.model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.Instant;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table(name="chat_messages")
public class ChatMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="sender_id")
    private User sender;
    @ManyToOne
    @JoinColumn(name="recipient_id")
    private User recipient;
    @Enumerated(EnumType.STRING)
    private MessageStatus status;
    @ManyToOne
    @JoinColumn(name="room_id")
    @JsonIgnore
    private ChatRoom room;
    private String content;
    private Timestamp timestamp;

    private Instant deliverAt;
    private Instant readAt;
}
