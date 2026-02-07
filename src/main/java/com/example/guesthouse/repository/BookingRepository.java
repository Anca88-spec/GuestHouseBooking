package com.example.guesthouse.repository;

import com.example.guesthouse.model.Booking;
import com.example.guesthouse.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByRoom(Room room);
}


