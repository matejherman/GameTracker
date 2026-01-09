package com.gametracker.gametracker.controller;


import com.gametracker.gametracker.service.ConsoleService;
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
@RequestMapping("/api/consoles/")
@RequiredArgsConstructor
public class ConsoleController {

    private final ConsoleService consoleService;

    @GetMapping
    public ResponseEntity<List<ConsoleRequests.GetConsoleDto>> getConsoles(){
        List<ConsoleRequests.GetConsoleDto> consoles = consoleService.getAllConsoles();
        return ResponseEntity.ok(consoles);
    }

    @PostMapping
    public ResponseEntity<ConsoleRequests.GetConsoleDto> createConsole(@RequestBody ConsoleRequests.CreateConsoleDto consoleDto){
        ConsoleRequests.GetConsoleDto createdConsole = consoleService.createConsole(consoleDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdConsole);
    }


}
