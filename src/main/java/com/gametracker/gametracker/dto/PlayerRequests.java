package com.gametracker.gametracker.dto;

import com.gametracker.gametracker.entity.Player;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.List;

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
        private String username;


    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class GetPlayerDto {
        private Long playerId;
        private String playerUsername;

        List<Long> consoles;
    }
}
