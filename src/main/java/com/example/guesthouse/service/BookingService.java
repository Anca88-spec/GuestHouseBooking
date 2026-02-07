package com.example.guesthouse.service;

import com.example.guesthouse.dto.BookingRequestDTO;
import com.example.guesthouse.dto.BookingResponseDTO;
import com.example.guesthouse.exception.ConflictException;
import com.example.guesthouse.model.Booking;
import com.example.guesthouse.model.Room;
import com.example.guesthouse.model.RoomStatus;
import com.example.guesthouse.repository.BookingRepository;
import com.example.guesthouse.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingService(BookingRepository bookingRepository,
                          RoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    public BookingResponseDTO createBooking(BookingRequestDTO dto) {
        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room " + dto.getRoomId() + " does not exist"));

        if (room.getStatus() == RoomStatus.MAINTENANCE) {
            throw new ConflictException("This Room is under maintenance and cannot be booked.");
        }

        List<Booking> existingBookings = bookingRepository.findByRoom(room);
        boolean overlap = existingBookings.stream().anyMatch(b ->
                !dto.getCheckOut().isBefore(b.getCheckIn()) &&
                        !dto.getCheckIn().isAfter(b.getCheckOut())
        );

        if (overlap) {
            throw new ConflictException("This Room is already booked for the selected dates.");
        }

        if (dto.getCheckOut().isBefore(dto.getCheckIn()) || dto.getCheckOut().isEqual(dto.getCheckIn())) {
            throw new RuntimeException("Check-out must be after check-in");
        }

        Booking booking = new Booking();
        booking.setGuestName(dto.getGuestName());
        booking.setCheckIn(dto.getCheckIn());
        booking.setCheckOut(dto.getCheckOut());
        booking.setRoom(room);

        Booking savedBooking = bookingRepository.save(booking);

        return mapToDTO(savedBooking);
    }

    public List<BookingResponseDTO> getBookingsByRoom(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room does not exist"));

        List<Booking> bookings = bookingRepository.findByRoom(room);
        return bookings.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private BookingResponseDTO mapToDTO(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.setBookingId(booking.getId());
        dto.setGuestName(booking.getGuestName());
        dto.setCheckIn(booking.getCheckIn());
        dto.setCheckOut(booking.getCheckOut());
        dto.setRoomId(booking.getRoom().getId());
        dto.setRoomStatus(booking.getRoom().getStatus().name());
        dto.setGuesthouseName(booking.getRoom().getGuesthouse().getName());
        dto.setGuesthouseLocation(booking.getRoom().getGuesthouse().getLocation());
        return dto;
    }
}


