package com.gametracker.gametracker;

import com.gametracker.gametracker.dto.GameRequests;
import com.gametracker.gametracker.entity.Console;
import com.gametracker.gametracker.entity.Game;
import com.gametracker.gametracker.entity.Player;
import com.gametracker.gametracker.repositories.ConsoleRepository;
import com.gametracker.gametracker.repositories.PlayerRepository;
import com.gametracker.gametracker.service.ConsoleService;
import com.gametracker.gametracker.service.GameService;
import com.gametracker.gametracker.service.PlayerService;
import com.gametracker.gametracker.entity.GameStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
@RequiredArgsConstructor
public class DatabaseTester implements CommandLineRunner {

    private final GameService gameService;
    private final PlayerRepository playerRepository;
    private final ConsoleRepository consoleRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=====================================");
        System.out.println("===== ZACATEK TESTU COMMAND LINE ====");
        System.out.println("=====================================");

        try {

            System.out.println("Vytvareni noveho playera");

            Player player = new Player();

            player.setUsername("Gamer");
            Player savedPlayer = playerRepository.save(player);

            System.out.println("Player s username: " + savedPlayer.getUsername() + ", jeho ID: " + savedPlayer.getId());

            System.out.println("Vytvareni nove konzole");

            Console console = new Console();

            console.setManufacturer("Sony");
            console.setTitle("PS5");

            Console savedConsole = consoleRepository.save(console);

            System.out.println("Console saved, manufacturer: " + savedConsole.getManufacturer() + ", title: " + savedConsole.getTitle() + ", ID: " + savedConsole.getId());

            GameRequests.CreateGameDto dto = new GameRequests.CreateGameDto();
            dto.setPlayerId(savedPlayer.getId());
            dto.setConsoleId(savedConsole.getId());
            dto.setTitle("METAL GEAR SOLID V");
            dto.setGameStatus(GameStatus.FINISHED);
            dto.setReleaseYear(2015);

            GameRequests.CreateGameDto dto2 = new GameRequests.CreateGameDto();
            dto2.setPlayerId(savedPlayer.getId());
            dto2.setConsoleId(savedConsole.getId());
            dto2.setTitle("WITCHER 3");
            dto2.setGameStatus(GameStatus.PLAYING);
            dto2.setReleaseYear(2015);

            System.out.println("Vytvareni nove hry, gameService.addGame()");

            GameRequests.GetGameDto savedGame = gameService.addGame(dto);
            GameRequests.GetGameDto savedGame2 = gameService.addGame(dto2);


            System.out.println("Game saved, gameId: " + savedGame.getGameId() + ", game title: " + savedGame.getTitle() + "| Console id: " + savedGame.getConsoleId());

            System.out.println("====== VYPIS VSECH HER ======");

            List<GameRequests.GetGameDto> allGames =  gameService.getAllGames();
            for (GameRequests.GetGameDto game : allGames) {
                System.out.println("Game title: " + game.getTitle() + ", status: " + game.getGameStatus() + ", player id: " + game.getPlayerId());
            }

            System.out.println("=====================================");
            System.out.println("============ TEST HOTOV =============");
            System.out.println("=====================================");

        } catch (Exception e){
            System.err.println("Chyba pri testu: " + e.getMessage());
            e.printStackTrace(System.err);
        }



    }
}




