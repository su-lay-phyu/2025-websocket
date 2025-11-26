package com.example.websocket.repository;

import com.example.websocket.model.entities.ChatMessage;
import com.example.websocket.model.entities.ChatRoom;
import com.example.websocket.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    @Query("SELECT m FROM ChatMessage m WHERE m.room.id = :roomId ORDER BY m.timestamp ASC")
    List<ChatMessage> findByRoom(@Param("roomId") Long roomId);

    // Fetch all messages in a room between two users (both directions)
    @Query("""
        SELECT m FROM ChatMessage m
        WHERE m.room = :room AND 
              ((m.sender = :user1 AND m.recipient = :user2) OR 
               (m.sender = :user2 AND m.recipient = :user1))
        ORDER BY m.timestamp ASC
    """)
    List<ChatMessage> findChatHistory(
            @Param("room") ChatRoom room,
            @Param("user1") User user1,
            @Param("user2") User user2
    );

    List<ChatMessage> findBySenderAndRecipientOrderByTimestampAsc(User sender, User recipient);


}
