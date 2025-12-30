package com.gametracker.gametracker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gametracker.gametracker.entity.Console;

import java.util.Optional;

public interface ConsoleRepository extends JpaRepository<Console, Long>{
    Optional<Console> findByManufacturer(String manufacturer);
}
