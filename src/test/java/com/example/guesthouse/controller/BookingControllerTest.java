package com.example.guesthouse.controller;

import com.example.guesthouse.dto.BookingRequestDTO;
import com.example.guesthouse.dto.BookingResponseDTO;
import com.example.guesthouse.service.BookingService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookingController.class)
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookingService bookingService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateBooking_success() throws Exception {

        LocalDate checkIn = LocalDate.now().plusDays(2);
        LocalDate checkOut = LocalDate.now().plusDays(5);

        String json = """
        {
          "guestName":"Mihaela Toader",
          "checkIn":"%s",
          "checkOut":"%s",
          "roomId":1
        }
        """.formatted(checkIn, checkOut);

        mockMvc.perform(post("/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());
    }


    @Test
    void testGetBookingsByRoom() throws Exception {
        BookingResponseDTO b1 = new BookingResponseDTO();
        b1.setBookingId(1L);
        b1.setGuestName("Ana");
        b1.setRoomStatus("BOOKED");

        BookingResponseDTO b2 = new BookingResponseDTO();
        b2.setBookingId(2L);
        b2.setGuestName("Paul");
        b2.setRoomStatus("BOOKED");

        Mockito.when(bookingService.getBookingsByRoom(1L))
                .thenReturn(List.of(b1, b2));

        mockMvc.perform(get("/bookings/room/1"))
                .andDo(org.springframework.test.web.servlet.result.MockMvcResultHandlers.print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].bookingId").value(1))
                .andExpect(jsonPath("$[1].guestName").value("Paul"));
    }
}
