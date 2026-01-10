package com.gametracker.gametracker.service;

import com.gametracker.gametracker.dto.PlayerRequests;
import com.gametracker.gametracker.entity.Player;
import com.gametracker.gametracker.repositories.PlayerRepository;
import jakarta.persistence.TableGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;

    @Transactional
    public PlayerRequests.GetPlayerDto newPlayer(PlayerRequests.CreatePlayerDto dto) {
        Player player = new Player();
        player.setUsername(dto.getUsername());
        Player saved =  playerRepository.save(player);

        return new PlayerRequests.GetPlayerDto(saved);
    }

    @Transactional
    public List<PlayerRequests.GetPlayerDto> getPlayers() {

        List<Player> players = playerRepository.findAll();
        List<PlayerRequests.GetPlayerDto> dtos = new ArrayList<>();

        for(Player player : players){
            PlayerRequests.GetPlayerDto dto = new PlayerRequests.GetPlayerDto(player);
            dtos.add(dto);
        }
        return dtos;
    }

    @Transactional
    public PlayerRequests.GetPlayerDto updatePlayer(Long id, PlayerRequests.CreatePlayerDto request) {
        if(!playerRepository.existsById(id)){
            throw new RuntimeException("Player with id: " + id + "does not exist");
        }

        Player playerToUpdate = playerRepository.findById(id).orElseThrow(() -> new RuntimeException("Player with id: " + id + " does not exist"));

        playerToUpdate.setUsername(request.getUsername());
        Player saved = playerRepository.save(playerToUpdate);
        return new PlayerRequests.GetPlayerDto(saved);
    }

    @Transactional
    public void deletePlayer(Long id){
        if(!playerRepository.existsById(id)){
            throw new RuntimeException("Player with id: " + id + "does not exist");
        }
        playerRepository.deleteById(id);
    }
}
