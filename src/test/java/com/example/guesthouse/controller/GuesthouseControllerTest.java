package com.example.guesthouse.controller;

import com.example.guesthouse.model.Guesthouse;
import com.example.guesthouse.service.GuesthouseService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GuesthouseController.class)
class GuesthouseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private GuesthouseService guesthouseService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateGuesthouse() throws Exception {

        Guesthouse guesthouse = new Guesthouse();
        guesthouse.setName("Test House");
        guesthouse.setLocation("Test City");

        Guesthouse savedGuesthouse = new Guesthouse();
        savedGuesthouse.setId(1L);
        savedGuesthouse.setName("Test House");
        savedGuesthouse.setLocation("Test City");

        when(guesthouseService.create(any(Guesthouse.class)))
                .thenReturn(savedGuesthouse);

        mockMvc.perform(post("/guesthouses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(guesthouse)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Test House"))
                .andExpect(jsonPath("$.location").value("Test City"));
    }

    @Test
    void testGetAllGuesthouses() throws Exception {

        Guesthouse g1 = new Guesthouse();
        g1.setId(1L);
        g1.setName("House 1");
        g1.setLocation("City 1");

        Guesthouse g2 = new Guesthouse();
        g2.setId(2L);
        g2.setName("House 2");
        g2.setLocation("City 2");

        when(guesthouseService.getAll()).thenReturn(List.of(g1, g2));

        mockMvc.perform(get("/guesthouses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].name").value("House 1"))
                .andExpect(jsonPath("$[0].location").value("City 1"))
                .andExpect(jsonPath("$[1].id").value(2L))
                .andExpect(jsonPath("$[1].name").value("House 2"))
                .andExpect(jsonPath("$[1].location").value("City 2"));
    }
}

