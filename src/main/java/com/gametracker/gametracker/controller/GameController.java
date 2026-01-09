package com.gametracker.gametracker.controller;

import com.gametracker.gametracker.dto.GameRequests;
import com.gametracker.gametracker.service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @GetMapping
    public ResponseEntity<List<GameRequests.GetGameDto>> getAllGames() {
        List<GameRequests.GetGameDto> gameDtos = gameService.getAllGames();
        return ResponseEntity.ok(gameDtos);
    }

    @PostMapping
    public ResponseEntity<GameRequests.GetGameDto> createGame(@RequestBody GameRequests.CreateGameDto createGameDto) {
        GameRequests.GetGameDto createdGame = gameService.addGame(createGameDto);
        return  ResponseEntity.status(HttpStatus.CREATED).body(createdGame);
    }
}
