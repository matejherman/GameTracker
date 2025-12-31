package com.gametracker.gametracker.dto;

import com.gametracker.gametracker.entity.GameStatus;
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
        private String title;
        private int releaseYear;
        private GameStatus gameStatus;
        private Long consoleId;
   }

   @Data
   public static class GetGameDto {
        private Long gameId;
        private String title;
        private int releaseYear;
        private GameStatus gameStatus;

        private String consoleName;
        private String consoleManufacturer;
   }
}
