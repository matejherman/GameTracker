package com.gametracker.gametracker.service;

import com.gametracker.gametracker.dto.GameRequests;
import com.gametracker.gametracker.entity.Console;
import com.gametracker.gametracker.entity.Game;
import com.gametracker.gametracker.entity.Player;
import com.gametracker.gametracker.exception.NotFoundException;
import com.gametracker.gametracker.repositories.ConsoleRepository;
import com.gametracker.gametracker.repositories.GameRepository;
import com.gametracker.gametracker.repositories.PlayerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;
    private final PlayerRepository playerRepository;
    private final ConsoleRepository consoleRepository;

    @Transactional
    public GameRequests.GetGameDto addGame(GameRequests.CreateGameDto dto) {

        Player player = playerRepository.findById(dto.getPlayerId()).orElseThrow(() -> new NotFoundException("Player", dto.getPlayerId()));

        Console console = consoleRepository.findById(dto.getConsoleId()).orElseThrow(() -> new NotFoundException("Console", dto.getConsoleId()));

        Game game = new Game(dto.getTitle(), dto.getReleaseYear(), dto.getGameStatus(), console, player);

        Game saved = gameRepository.save(game);
        return new GameRequests.GetGameDto(saved);
    }

    @Transactional
    public List<GameRequests.GetGameDto> getAllGames() {
        List<Game> games = gameRepository.findAll();
        List<GameRequests.GetGameDto> dtoGames = new ArrayList<>();
        for (Game game : games) {
            dtoGames.add(new GameRequests.GetGameDto(game));
        }
        return dtoGames;
    }

    @Transactional
    public GameRequests.GetGameDto updateGame(Long id, GameRequests.CreateGameDto request) {

        Game gameToUpdate = gameRepository.findById(id).orElseThrow(() -> new NotFoundException("Game", id));

        gameToUpdate.setTitle(request.getTitle());
        gameToUpdate.setReleaseYear(request.getReleaseYear());
        gameToUpdate.setGameStatus(request.getGameStatus());

        if(!gameToUpdate.getConsole().getId().equals(request.getConsoleId())) {
            Console newConsole = consoleRepository.findById(request.getConsoleId()).orElseThrow(
                    () -> new NotFoundException( "Console", request.getConsoleId()));
            gameToUpdate.setConsole(newConsole);
        }

        if(!gameToUpdate.getPlayer().getId().equals(request.getPlayerId())) {
            Player newPlayer = playerRepository.findById(request.getPlayerId()).orElseThrow(
                    () -> new NotFoundException( "Console", request.getConsoleId()));
            gameToUpdate.setPlayer(newPlayer);
        }

        Game saved = gameRepository.save(gameToUpdate);
        return new GameRequests.GetGameDto(saved);
    }

    @Transactional
    public void deleteGame(Long id) {
        if(!gameRepository.existsById(id)) {
            throw new NotFoundException("Game", id);
        }
        gameRepository.deleteById(id);
    }




}
