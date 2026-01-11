package com.gametracker.gametracker.service;

import com.gametracker.gametracker.dto.ConsoleRequests;
import com.gametracker.gametracker.entity.Console;
import com.gametracker.gametracker.exception.NotFoundException;
import com.gametracker.gametracker.repositories.ConsoleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsoleService {

    private final ConsoleRepository consoleRepository;

    @Transactional
    public ConsoleRequests.GetConsoleDto createConsole(ConsoleRequests.CreateConsoleDto createConsoleDto) {
        Console console = new Console(createConsoleDto.getConsoleTitle(), createConsoleDto.getConsoleManufacturer());
        Console saved = consoleRepository.save(console);

        return new ConsoleRequests.GetConsoleDto(saved);
    }

    @Transactional
    public List<ConsoleRequests.GetConsoleDto> getAllConsoles() {
        return consoleRepository.findAll()
                .stream()
                .map(ConsoleRequests.GetConsoleDto::new)
                .toList();
    }

    @Transactional
    public ConsoleRequests.GetConsoleDto updateConsole(Long id, ConsoleRequests.CreateConsoleDto request) {

        Console consoleToUpdate = consoleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Console", id));

        consoleToUpdate.setTitle(request.getConsoleTitle());
        consoleToUpdate.setManufacturer(request.getConsoleManufacturer());
        Console saved = consoleRepository.save(consoleToUpdate);

        return new ConsoleRequests.GetConsoleDto(saved);
    }

    @Transactional
    public void deleteConsole(Long id) {
        if(!consoleRepository.existsById(id)) {
            throw new NotFoundException("Console", id);
        }
        consoleRepository.deleteById(id);
    }
}