package com.gametracker.gametracker.controller;

import com.gametracker.gametracker.dto.GameRequests;
import com.gametracker.gametracker.dto.PlayerRequests;
import com.gametracker.gametracker.service.GameService;
import jakarta.validation.Valid;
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
    public ResponseEntity<GameRequests.GetGameDto> createGame(@Valid @RequestBody GameRequests.CreateGameDto createGameDto) {
        GameRequests.GetGameDto createdGame = gameService.addGame(createGameDto);
        return  ResponseEntity.status(HttpStatus.CREATED).body(createdGame);
    }

    @PutMapping("/{id}")
    ResponseEntity<GameRequests.GetGameDto> updateGame(@PathVariable Long id, @Valid @RequestBody GameRequests.CreateGameDto request){
        GameRequests.GetGameDto updatedGame = gameService.updateGame(id, request);
        return ResponseEntity.ok(updatedGame);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
}
