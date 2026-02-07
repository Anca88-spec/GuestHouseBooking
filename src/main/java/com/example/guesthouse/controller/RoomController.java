package com.example.guesthouse.controller;

import com.example.guesthouse.dto.RoomRequestDTO;
import com.example.guesthouse.dto.RoomResponseDTO;
import com.example.guesthouse.model.Room;
import com.example.guesthouse.model.RoomStatus;
import com.example.guesthouse.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @PostMapping("/guesthouse/{guesthouseId}")
    public RoomResponseDTO addRoom(
            @PathVariable Long guesthouseId,
            @RequestBody Room room) {
        return service.addRoom(guesthouseId, room);
    }

    @GetMapping("/guesthouse/{guesthouseId}")
    public List<RoomResponseDTO> getRooms(@PathVariable Long guesthouseId) {
        return service.getRoomsByGuesthouse(guesthouseId);
    }

    @PatchMapping("/{roomId}/status")
    public RoomResponseDTO updateStatus(
            @PathVariable Long roomId,
            @RequestParam RoomStatus status) {
        return service.updateStatus(roomId, status);
    }

    @PutMapping("/{roomId}")
    public RoomResponseDTO replaceRoom(
            @PathVariable Long roomId,
            @RequestBody RoomRequestDTO dto) {

        Room room = new Room();
        room.setRoomNumber(dto.getRoomNumber());
        room.setCapacity(dto.getCapacity());
        room.setPricePerNight(dto.getPricePerNight());
        room.setStatus(dto.getStatus() != null ? RoomStatus.valueOf(dto.getStatus()) : RoomStatus.AVAILABLE);

        return service.replaceRoom(roomId, room);
    }
}


