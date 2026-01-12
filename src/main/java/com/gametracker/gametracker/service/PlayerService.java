package com.gametracker.gametracker.service;

import com.gametracker.gametracker.dto.PlayerRequests;
import com.gametracker.gametracker.entity.Console;
import com.gametracker.gametracker.entity.Player;
import com.gametracker.gametracker.exception.NotFoundException;
import com.gametracker.gametracker.repositories.ConsoleRepository;
import com.gametracker.gametracker.repositories.PlayerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final ConsoleRepository consoleRepository;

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
    public PlayerRequests.GetPlayerDto getPlayerByID(Long id){
        Player player = playerRepository.findById(id).orElseThrow(()->new NotFoundException("Player", id));
        return new PlayerRequests.GetPlayerDto(player);
    }

    @Transactional
    public PlayerRequests.GetPlayerDto addConsoleToPlayer(Long playerID, Long consoleID) {
        Player player = playerRepository.findById(playerID).orElseThrow(()->new NotFoundException("Player", playerID));
        Console console = consoleRepository.findById(consoleID).orElseThrow(()->new NotFoundException("Console", consoleID));

        player.getOwnedConsoles().add(console);
        Player updatedPlayer = playerRepository.save(player);
        return new PlayerRequests.GetPlayerDto(updatedPlayer);
    }

    @Transactional
    public PlayerRequests.GetPlayerDto updatePlayer(Long id, PlayerRequests.CreatePlayerDto request) {
        if(!playerRepository.existsById(id)){
            throw new NotFoundException("Player", id);
        }

        Player playerToUpdate = playerRepository.findById(id).orElseThrow(() -> new NotFoundException("Player", id));

        playerToUpdate.setUsername(request.getUsername());
        Player saved = playerRepository.save(playerToUpdate);
        return new PlayerRequests.GetPlayerDto(saved);
    }

    @Transactional
    public void deletePlayer(Long id){
        if(!playerRepository.existsById(id)){
            throw new NotFoundException("Player", id);
        }
        playerRepository.deleteById(id);
    }

    @Transactional
    public List<PlayerRequests.GetPlayerDto> getPlayersByConsoleManufacturer(String consoleManufacturer) {

        if (consoleManufacturer == null || consoleManufacturer.trim().isEmpty()) {
            return List.of();
        }
        List<Player> players = playerRepository.findPlayersByManufacturer(consoleManufacturer);
        List<PlayerRequests.GetPlayerDto> dtos = new ArrayList<>();
        for(Player player : players){
            PlayerRequests.GetPlayerDto dto = new PlayerRequests.GetPlayerDto(player);
            dtos.add(dto);
        }
        return dtos;
    }
}
