package com.gametracker.gametracker.service;

import com.gametracker.gametracker.entity.Player;
import com.gametracker.gametracker.repositories.PlayerRepository;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class PlayerServiceTest { //Unit testy

    @Mock
    private PlayerRepository playerRepository;

    @InjectMocks
    private PlayerService playerService;

    @Test
    public void shouldReturnAllPlayers() {
        Player p = new Player();
        p.setUsername("Test");
        Mockito.when(playerRepository.findAll()).thenReturn(List.of(p));

        List<?> players = playerService.getPlayers();

        Assertions.assertEquals(1, players.size());
    }

    @Test
    public void shouldThrowExceptionWhenPlayerNotFound() {
        Mockito.when(playerRepository.findById(1L)).thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class, () -> {
            playerService.getPlayerByID(1L);
        });
    }


}
