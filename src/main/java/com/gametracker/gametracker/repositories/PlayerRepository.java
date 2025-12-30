package com.gametracker.gametracker.repositories;

import com.gametracker.gametracker.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlayerRepository extends JpaRepository<Player, Long>{
    Optional<Player> findByUsername(String username);
}
