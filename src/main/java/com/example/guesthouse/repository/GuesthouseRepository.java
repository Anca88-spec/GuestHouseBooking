package com.example.guesthouse.repository;

import com.example.guesthouse.model.Guesthouse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuesthouseRepository extends JpaRepository<Guesthouse, Long> {
}
