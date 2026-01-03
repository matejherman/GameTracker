package com.gametracker.gametracker.service;

import com.gametracker.gametracker.dto.PlayerRequests;
import com.gametracker.gametracker.entity.Player;
import com.gametracker.gametracker.repositories.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerRequests.GetPlayerDto newPlayer(PlayerRequests.GetPlayerDto dto) {
        Player player = new Player();
        player.setUsername(dto.getPlayerUsername());
        Player saved =  playerRepository.save(player);

        return new PlayerRequests.GetPlayerDto(saved);
    }

    public List<PlayerRequests.GetPlayerDto> getPlayers() {

        List<Player> players = playerRepository.findAll();
        List<PlayerRequests.GetPlayerDto> dtos = new ArrayList<>();

        for(Player player : players){
            PlayerRequests.GetPlayerDto dto = new PlayerRequests.GetPlayerDto(player);
            dtos.add(dto);
        }
        return dtos;
    }
}
