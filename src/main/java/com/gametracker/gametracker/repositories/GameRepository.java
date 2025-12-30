package com.gametracker.gametracker.repositories;

import com.gametracker.gametracker.entity.Game;
import com.gametracker.gametracker.entity.GameStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GameRepository extends  JpaRepository<Game, Long> {
    Optional<Game> findByGameStatus(GameStatus status);
}
