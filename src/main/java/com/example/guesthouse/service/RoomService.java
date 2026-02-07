package com.example.guesthouse.service;

import com.example.guesthouse.dto.RoomResponseDTO;
import com.example.guesthouse.model.*;
import com.example.guesthouse.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepo;
    private final GuesthouseRepository guesthouseRepo;

    public RoomService(RoomRepository roomRepo, GuesthouseRepository guesthouseRepo) {
        this.roomRepo = roomRepo;
        this.guesthouseRepo = guesthouseRepo;
    }

    public RoomResponseDTO addRoom(Long guesthouseId, Room room) {
        Guesthouse guesthouse = guesthouseRepo.findById(guesthouseId)
                .orElseThrow(() -> new RuntimeException("Guesthouse not found"));

        room.setGuesthouse(guesthouse);

        if (room.getStatus() == null) {
            room.setStatus(RoomStatus.AVAILABLE);
        }

        Room saved = roomRepo.save(room);
        return mapToDTO(saved);
    }

    public List<RoomResponseDTO> getRoomsByGuesthouse(Long guesthouseId) {
        List<Room> rooms = roomRepo.findByGuesthouseId(guesthouseId);
        return rooms.stream().map(this::mapToDTO).toList();
    }

    public RoomResponseDTO updateStatus(Long roomId, RoomStatus status) {
        Room room = roomRepo.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        room.setStatus(status);
        return mapToDTO(roomRepo.save(room));
    }

    public RoomResponseDTO replaceRoom(Long roomId, Room newRoomData) {
        Room room = roomRepo.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        room.setRoomNumber(newRoomData.getRoomNumber());
        room.setCapacity(newRoomData.getCapacity());
        room.setPricePerNight(newRoomData.getPricePerNight());
        room.setStatus(newRoomData.getStatus() != null ? newRoomData.getStatus() : RoomStatus.AVAILABLE);

        return mapToDTO(roomRepo.save(room));
    }

    private RoomResponseDTO mapToDTO(Room room) {
        RoomResponseDTO dto = new RoomResponseDTO();
        dto.setId(room.getId());
        dto.setRoomNumber(room.getRoomNumber());
        dto.setCapacity(room.getCapacity());
        dto.setPricePerNight(room.getPricePerNight());
        dto.setStatus(room.getStatus().name());
        dto.setGuesthouseName(room.getGuesthouse().getName());
        dto.setGuesthouseLocation(room.getGuesthouse().getLocation());
        return dto;
    }
}




