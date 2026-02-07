package com.example.guesthouse.controller;

import com.example.guesthouse.dto.RoomRequestDTO;
import com.example.guesthouse.dto.RoomResponseDTO;
import com.example.guesthouse.model.Room;
import com.example.guesthouse.model.RoomStatus;
import com.example.guesthouse.service.RoomService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RoomController.class)
class RoomControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RoomService roomService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddRoom() throws Exception {
        Room room = new Room();
        room.setRoomNumber(101);
        room.setCapacity(2);
        room.setPricePerNight(100);
        room.setStatus(RoomStatus.AVAILABLE);

        RoomResponseDTO response = new RoomResponseDTO();
        response.setId(1L);
        response.setRoomNumber(101);
        response.setCapacity(2);
        response.setPricePerNight(100);
        response.setStatus("AVAILABLE");
        response.setGuesthouseName("Casa Dana");
        response.setGuesthouseLocation("Cluj");

        Mockito.when(roomService.addRoom(Mockito.eq(1L), Mockito.any(Room.class)))
                .thenReturn(response);

        mockMvc.perform(post("/rooms/guesthouse/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(room)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.roomNumber", is(101)))
                .andExpect(jsonPath("$.capacity", is(2)))
                .andExpect(jsonPath("$.pricePerNight", is(100.0)))
                .andExpect(jsonPath("$.status", is("AVAILABLE")));
    }

    @Test
    void testGetRoomsByGuesthouse() throws Exception {
        RoomResponseDTO response = new RoomResponseDTO();
        response.setId(1L);
        response.setRoomNumber(101);
        response.setCapacity(2);
        response.setPricePerNight(100);
        response.setStatus("AVAILABLE");
        response.setGuesthouseName("Casa Dana");
        response.setGuesthouseLocation("Cluj");

        Mockito.when(roomService.getRoomsByGuesthouse(1L))
                .thenReturn(List.of(response));

        mockMvc.perform(get("/rooms/guesthouse/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].roomNumber", is(101)));
    }

    @Test
    void testUpdateRoomStatus() throws Exception {
        RoomResponseDTO response = new RoomResponseDTO();
        response.setId(1L);
        response.setRoomNumber(101);
        response.setCapacity(2);
        response.setPricePerNight(100);
        response.setStatus("BOOKED");

        Mockito.when(roomService.updateStatus(1L, RoomStatus.BOOKED))
                .thenReturn(response);

        mockMvc.perform(patch("/rooms/1/status")
                        .param("status", "BOOKED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is("BOOKED")));
    }

    @Test
    void testReplaceRoom() throws Exception {
        RoomRequestDTO request = new RoomRequestDTO();
        request.setRoomNumber(202);
        request.setCapacity(4);
        request.setPricePerNight(200);
        request.setStatus("AVAILABLE");

        RoomResponseDTO response = new RoomResponseDTO();
        response.setId(1L);
        response.setRoomNumber(202);
        response.setCapacity(4);
        response.setPricePerNight(200);
        response.setStatus("AVAILABLE");

        Mockito.when(roomService.replaceRoom(Mockito.eq(1L), Mockito.any(Room.class)))
                .thenReturn(response);

        mockMvc.perform(put("/rooms/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.roomNumber", is(202)))
                .andExpect(jsonPath("$.capacity", is(4)));
    }
}

