package com.gametracker.gametracker.dto;

import com.gametracker.gametracker.entity.Console;
import com.gametracker.gametracker.entity.Player;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlayerRequests {

    private Long consoleId;
    private List<CreatePlayerDto> players;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CreatePlayerDto {

        @NotBlank(message = "Username required")
        @Size(min = 3, max = 50, message = "Username must be 3 from 50 characters long")
        private String username;

        private List<Long> ownedConsoleIds;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class GetPlayerDto {
        private Long playerId;
        private String playerUsername;
        private int gamesCount;
        List<String> ownedConsoles;

        public GetPlayerDto(Player player) {
            this.playerId = player.getId();
            this.playerUsername = player.getUsername();
            this.gamesCount = player.getGames() != null ? player.getGames().size() : 0;

            this.ownedConsoles = player.getOwnedConsoles().stream()
                    .map(Console::getTitle)
                    .toList();
        }
    }
}
