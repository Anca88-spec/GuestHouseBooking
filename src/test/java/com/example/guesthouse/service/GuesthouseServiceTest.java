package com.example.guesthouse.service;

import com.example.guesthouse.model.Guesthouse;
import com.example.guesthouse.repository.GuesthouseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GuesthouseServiceTest {

    @Mock
    private GuesthouseRepository repository;

    @InjectMocks
    private GuesthouseService service;

    private Guesthouse guesthouse;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        guesthouse = new Guesthouse("Sunrise Guesthouse", "Bucharest");
        guesthouse.setId(1L);
    }

    @Test
    void testCreateGuesthouse() {
        when(repository.save(any(Guesthouse.class))).thenReturn(guesthouse);
        Guesthouse saved = service.create(guesthouse);
        assertEquals("Sunrise Guesthouse", saved.getName());
        verify(repository, times(1)).save(guesthouse);
    }

    @Test
    void testGetAllGuesthouses() {
        when(repository.findAll()).thenReturn(List.of(guesthouse));
        List<Guesthouse> all = service.getAll();
        assertEquals(1, all.size());
    }

    @Test
    void testGetByIdSuccess() {
        when(repository.findById(1L)).thenReturn(Optional.of(guesthouse));
        Guesthouse found = service.getById(1L);
        assertEquals("Bucharest", found.getLocation());
    }

    @Test
    void testGetByIdNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertEquals("Guesthouse not found", ex.getMessage());
    }
}
