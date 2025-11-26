package com.example.websocket.repository;

import com.example.websocket.model.entities.ChatRoom;
import com.example.websocket.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    @Query("SELECT c FROM ChatRoom c WHERE (c.user1.id=:userId) OR (c.user2.id=:userId)")
    List<ChatRoom> findByUser(@Param("userId") Long userId);

    @Query("SELECT c FROM ChatRoom c WHERE (c.user1.id = :user1 AND c.user2.id = :user2) " +
            "OR (c.user1.id = :user2 AND c.user2.id = :user1)")
    Optional<ChatRoom> findBetween(@Param("user1") Long user1, @Param("user2") Long user2);


}
