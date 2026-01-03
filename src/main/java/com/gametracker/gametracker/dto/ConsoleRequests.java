package com.gametracker.gametracker.dto;

import com.gametracker.gametracker.entity.Console;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsoleRequests {

    private Long playerId;
    List<CreateConsoleDto> consoles;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CreateConsoleDto {
        private String consoleManufacturer;
        private String consoleTitle;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class GetConsoleDto {
        private String consoleManufacturer;
        private String consoleTitle;
        private Long consoleId;

        public GetConsoleDto(Console saved) {
            this.consoleManufacturer = saved.getManufacturer();
            this.consoleTitle = saved.getTitle();
            this.consoleId = saved.getId();
        }
    }
}
