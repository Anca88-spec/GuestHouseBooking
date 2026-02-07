package com.example.guesthouse.repository;

import com.example.guesthouse.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByGuesthouseId(Long guesthouseId);
}

