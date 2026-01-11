package com.gametracker.gametracker.repositories;

import com.gametracker.gametracker.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PlayerRepository extends JpaRepository<Player, Long>{

    @Query("SELECT DISTINCT p FROM Player p JOIN p.games g JOIN g.console c WHERE c.manufacturer = :manufacturer")
    List<Player> findPlayersByManufacturer(@Param("manufacturer") String manufacturer);

    Optional<Player> findByUsername(String username);
}
