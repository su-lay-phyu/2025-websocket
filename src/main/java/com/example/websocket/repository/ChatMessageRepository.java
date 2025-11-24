package com.example.websocket.repository;

import com.example.websocket.model.entities.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    @Query("SELECT m FROM ChatMessage m WHERE m.room.id = :roomId ORDER BY m.timestamp ASC")
    List<ChatMessage> findByRoom(@Param("roomId") Long roomId);

    List<ChatMessage> findBySenderAndRecipientOrderByTimestampAsc(User sender, User recipient);


}
