package com.gametracker.gametracker.controller;

import com.gametracker.gametracker.exception.NotFoundException;
import com.gametracker.gametracker.service.PlayerService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.*;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class PlayerControllerTest { // API test

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PlayerService playerService;

    @Test
    public void shouldReturnOkForGetAllPlayers() throws Exception {

        mockMvc.perform(get("/api/players"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"));
    }

    @Test
    public void shouldReturnNotFoundForInvalidId() throws Exception {
        Mockito.when(playerService.getPlayerByID(999L))
                .thenThrow(new NotFoundException("Player not found", 999L));

        mockMvc.perform(get("/api/players/999"))
                .andExpect(status().isNotFound());
    }
}