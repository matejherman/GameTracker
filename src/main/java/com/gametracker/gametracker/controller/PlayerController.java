package com.gametracker.gametracker.controller;


import com.gametracker.gametracker.dto.GameRequests;
import com.gametracker.gametracker.repositories.PlayerRepository;
import com.gametracker.gametracker.service.PlayerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.gametracker.gametracker.dto.PlayerRequests;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;
    private final PlayerRepository playerRepository;

    @GetMapping
    public ResponseEntity<List<PlayerRequests.GetPlayerDto>> allPlayers(){
        List<PlayerRequests.GetPlayerDto> playerDtos = playerService.getPlayers();
        return ResponseEntity.ok(playerDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerRequests.GetPlayerDto> getPlayerById(@PathVariable Long id){
        return ResponseEntity.ok(playerService.getPlayerByID(id));
    }

    @PostMapping
    public ResponseEntity<PlayerRequests.GetPlayerDto> createPlayer(@Valid @RequestBody PlayerRequests.CreatePlayerDto playerDto){
        PlayerRequests.GetPlayerDto createdPlayer = playerService.newPlayer(playerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPlayer);
    }

    @PostMapping("/{playerID}/consoles/{consoleID}")
    public ResponseEntity<PlayerRequests.GetPlayerDto> addConsoleToPlayer(@PathVariable Long playerID, @PathVariable Long consoleID){
        return ResponseEntity.ok(playerService.addConsoleToPlayer(playerID, consoleID));
    }

    @PutMapping("/{id}")
    ResponseEntity<PlayerRequests.GetPlayerDto> updatePlayer(@PathVariable Long id, @Valid @RequestBody PlayerRequests.CreatePlayerDto request){
        PlayerRequests.GetPlayerDto updatedPlayer = playerService.updatePlayer(id, request);
        return ResponseEntity.ok(updatedPlayer);
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deletePlayer(@PathVariable Long id){
        playerService.deletePlayer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    ResponseEntity<List<PlayerRequests.GetPlayerDto>> getPlayersByManufacturer(@RequestParam("manufacturer") String consoleManufacturer){
        return ResponseEntity.ok(playerService.getPlayersByConsoleManufacturer(consoleManufacturer));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

}
