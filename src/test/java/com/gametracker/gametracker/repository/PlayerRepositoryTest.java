package com.gametracker.gametracker.repository;

import com.gametracker.gametracker.entity.Player;
import com.gametracker.gametracker.repositories.PlayerRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

@DataJpaTest
public class PlayerRepositoryTest { // Integration test - Data
    @Autowired
    private PlayerRepository playerRepository;

    @Test
    void shouldSaveAndFindPlayer(){
        Player player = new Player();
        player.setUsername("TestUsername");

        Player savedPlayer = playerRepository.save(player);

        Assertions.assertNotNull(savedPlayer.getId());
        Assertions.assertEquals("TestUsername", savedPlayer.getUsername());
    }

    @Test
    void shouldReturnEmptyWhenPlayerIsNotFound(){
        Optional<Player> player = playerRepository.findById(999L);
        Assertions.assertTrue(player.isEmpty());
    }
}
