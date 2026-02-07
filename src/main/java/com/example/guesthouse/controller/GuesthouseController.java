package com.example.guesthouse.controller;

import com.example.guesthouse.model.Guesthouse;
import com.example.guesthouse.service.GuesthouseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/guesthouses")
public class GuesthouseController {

    private final GuesthouseService service;

    public GuesthouseController(GuesthouseService service) {
        this.service = service;
    }

    @PostMapping
    public Guesthouse create(@RequestBody Guesthouse guesthouse) {
        return service.create(guesthouse);
    }

    @GetMapping
    public List<Guesthouse> getAll() {
        return service.getAll();
    }
}

