package com.example.guesthouse.service;

import com.example.guesthouse.model.Guesthouse;
import com.example.guesthouse.repository.GuesthouseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuesthouseService {

    private final GuesthouseRepository repository;

    public GuesthouseService(GuesthouseRepository repository) {
        this.repository = repository;
    }

    public Guesthouse create(Guesthouse guesthouse) {
        return repository.save(guesthouse);
    }

    public List<Guesthouse> getAll() {
        return repository.findAll();
    }

    public Guesthouse getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guesthouse not found"));
    }
}

