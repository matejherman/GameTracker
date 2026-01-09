package com.gametracker.gametracker.service;

import com.gametracker.gametracker.dto.ConsoleRequests;
import com.gametracker.gametracker.entity.Console;
import com.gametracker.gametracker.repositories.ConsoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsoleService {

    private final ConsoleRepository consoleRepository;

    public ConsoleRequests.GetConsoleDto createConsole(ConsoleRequests.CreateConsoleDto createConsoleDto) {
        Console console = new Console(createConsoleDto.getConsoleTitle(), createConsoleDto.getConsoleManufacturer());
        Console saved = consoleRepository.save(console);

        return new ConsoleRequests.GetConsoleDto(saved);
    }

    public List<ConsoleRequests.GetConsoleDto> getAllConsoles() {
        return consoleRepository.findAll()
                .stream()
                .map(ConsoleRequests.GetConsoleDto::new)
                .toList();
    }
}