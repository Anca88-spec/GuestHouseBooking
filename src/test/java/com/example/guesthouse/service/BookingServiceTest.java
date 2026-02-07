package com.example.guesthouse.service;

import com.example.guesthouse.dto.BookingRequestDTO;
import com.example.guesthouse.dto.BookingResponseDTO;
import com.example.guesthouse.exception.ConflictException;
import com.example.guesthouse.model.*;
import com.example.guesthouse.repository.BookingRepository;
import com.example.guesthouse.repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepo;

    @Mock
    private RoomRepository roomRepo;

    @InjectMocks
    private BookingService service;

    private Room room;
    private Guesthouse guesthouse;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        guesthouse = new Guesthouse("Sunrise Guesthouse", "Bucharest");
        guesthouse.setId(1L);

        room = new Room();
        room.setId(1L);
        room.setRoomNumber(101);
        room.setCapacity(2);
        room.setPricePerNight(100.0);
        room.setStatus(RoomStatus.AVAILABLE);
        room.setGuesthouse(guesthouse);
    }

    @Test
    void testCreateBookingSuccess() {
        BookingRequestDTO dto = new BookingRequestDTO();
        dto.setGuestName("Dana");
        dto.setRoomId(1L);
        dto.setCheckIn(LocalDate.now().plusDays(1));
        dto.setCheckOut(LocalDate.now().plusDays(2));

        when(roomRepo.findById(1L)).thenReturn(Optional.of(room));
        when(bookingRepo.findByRoom(room)).thenReturn(List.of());
        when(bookingRepo.save(any())).thenAnswer(i -> i.getArgument(0));

        BookingResponseDTO response = service.createBooking(dto);
        assertEquals("Dana", response.getGuestName());
    }

    @Test
    void testCreateBookingConflict() {
        BookingRequestDTO dto = new BookingRequestDTO();
        dto.setGuestName("Dana");
        dto.setRoomId(1L);
        dto.setCheckIn(LocalDate.now().plusDays(1));
        dto.setCheckOut(LocalDate.now().plusDays(2));

        room.setStatus(RoomStatus.MAINTENANCE);
        when(roomRepo.findById(1L)).thenReturn(Optional.of(room));

        assertThrows(ConflictException.class, () -> service.createBooking(dto));
    }
}

