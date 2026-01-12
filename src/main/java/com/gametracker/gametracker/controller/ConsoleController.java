package com.gametracker.gametracker.controller;


import com.gametracker.gametracker.dto.PlayerRequests;
import com.gametracker.gametracker.entity.Console;
import com.gametracker.gametracker.service.ConsoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.gametracker.gametracker.dto.ConsoleRequests;

import java.util.List;

@RestController
@RequestMapping("/api/consoles")
@RequiredArgsConstructor
public class ConsoleController {

    private final ConsoleService consoleService;

    @GetMapping
    public ResponseEntity<List<ConsoleRequests.GetConsoleDto>> getConsoles(){
        List<ConsoleRequests.GetConsoleDto> consoles = consoleService.getAllConsoles();
        return ResponseEntity.ok(consoles);
    }

    @PostMapping
    public ResponseEntity<ConsoleRequests.GetConsoleDto> createConsole(@Valid @RequestBody ConsoleRequests.CreateConsoleDto consoleDto){
        ConsoleRequests.GetConsoleDto createdConsole = consoleService.createConsole(consoleDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdConsole);
    }

    @PutMapping("/{id}")
    ResponseEntity<ConsoleRequests.GetConsoleDto> updateConsole(@PathVariable Long id, @Valid @RequestBody ConsoleRequests.CreateConsoleDto request){
        ConsoleRequests.GetConsoleDto updatedConsole = consoleService.updateConsole(id, request);
        return ResponseEntity.ok(updatedConsole);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConsole(@PathVariable Long id){
        consoleService.deleteConsole(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }


}
