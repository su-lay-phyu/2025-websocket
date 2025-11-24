package com.example.websocket.model.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@Table(name="chat_rooms",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"user1_id","user2_id"})})
public class ChatRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="user1_id")
    private User user1;
    @ManyToOne
    @JoinColumn(name="user2_id")
    private User user2;

    @OneToOne
    @JoinColumn(name="last_message_id")
    private ChatMessage lastMessage;

    private Instant createdAt;

    private Instant updatedAt;
}
