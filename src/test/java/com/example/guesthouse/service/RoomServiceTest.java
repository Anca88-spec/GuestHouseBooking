package com.example.guesthouse.service;

import com.example.guesthouse.dto.RoomResponseDTO;
import com.example.guesthouse.model.*;
import com.example.guesthouse.repository.GuesthouseRepository;
import com.example.guesthouse.repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoomServiceTest {

    @Mock
    private RoomRepository roomRepo;

    @Mock
    private GuesthouseRepository guesthouseRepo;

    @InjectMocks
    private RoomService service;

    private Guesthouse guesthouse;
    private Room room;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        guesthouse = new Guesthouse("Sunrise Guesthouse", "Bucharest");
        guesthouse.setId(1L);

        room = new Room();
        room.setRoomNumber(101);
        room.setCapacity(2);
        room.setPricePerNight(120.0);
        room.setStatus(RoomStatus.AVAILABLE);
        room.setGuesthouse(guesthouse);
        room.setId(1L);
    }

    @Test
    void testAddRoom() {
        when(guesthouseRepo.findById(1L)).thenReturn(Optional.of(guesthouse));
        when(roomRepo.save(any(Room.class))).thenReturn(room);

        RoomResponseDTO dto = service.addRoom(1L, room);
        assertEquals(101, dto.getRoomNumber());
    }

    @Test
    void testGetRoomsByGuesthouse() {
        when(roomRepo.findByGuesthouseId(1L)).thenReturn(List.of(room));
        List<RoomResponseDTO> rooms = service.getRoomsByGuesthouse(1L);
        assertEquals(1, rooms.size());
    }

    @Test
    void testUpdateStatus() {
        when(roomRepo.findById(1L)).thenReturn(Optional.of(room));
        when(roomRepo.save(any(Room.class))).thenReturn(room);

        RoomResponseDTO dto = service.updateStatus(1L, RoomStatus.BOOKED);
        assertEquals("BOOKED", dto.getStatus());
    }
}

