package com.gametracker.gametracker.dto;

import com.gametracker.gametracker.entity.GameStatus;
import com.gametracker.gametracker.entity.Game;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameRequests {
    private Long playerId;
    private List<CreateGameDto> games;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CreateGameDto {

        @NotNull(message = "Player ID required")
        private Long playerId;

        @NotBlank
        private String title;

        private int releaseYear;

        @NotNull(message = "Game status required")
        private GameStatus gameStatus;

        @NotNull(message = "Console ID required")
        private Long consoleId;

        public CreateGameDto(Game game){
            this.playerId = game.getPlayer().getId();
            this.title = game.getTitle();
            this.releaseYear = game.getReleaseYear();
            this.gameStatus = game.getGameStatus();
            this.consoleId = game.getConsole().getId();
        }
   }

   @Data
   public static class GetGameDto {
        private Long playerId;
        private Long gameId;
        private String title;
        private int releaseYear;
        private GameStatus gameStatus;

        private Long consoleId;
        private String consoleTitle;
        private String consoleManufacturer;

       public GetGameDto(Game game){
           this.gameId = game.getId();
           this.playerId = game.getPlayer().getId();
           this.title = game.getTitle();
           this.releaseYear = game.getReleaseYear();
           this.gameStatus = game.getGameStatus();
           this.consoleId = game.getConsole().getId();
           this.consoleManufacturer = game.getConsole().getManufacturer();
           this.consoleTitle = game.getConsole().getTitle();
       }
   }
}
