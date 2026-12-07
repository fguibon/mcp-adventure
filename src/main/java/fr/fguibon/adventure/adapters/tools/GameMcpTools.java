
package fr.fguibon.adventure.adapters.tools;

import fr.fguibon.adventure.adapters.McpResponseDto;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import fr.fguibon.adventure.application.game.GameService;

import java.util.UUID;

@Component
public class GameMcpTools {

    private final GameService gameService;

    public GameMcpTools(GameService gameService) {
        this.gameService = gameService;
    }

    @McpTool(
        name = "start_new_game",
        description = "Start a new game session, it returns information including the sessionId mandatory for other tools"
    )
    public McpResponseDto startNewGame(
        @McpToolParam(
                description = "Name of the player character, mandatory"
        )
        String characterName) {
        return new McpResponseDto(true, gameService.startNewGame(characterName), null);
    }

    @McpTool(
        name = "get_character_status",
        description = "Browse the character information : "
                + "name, health, current location and equipped weapon."
    )
    public McpResponseDto getCharacterStatus(
        @McpToolParam(
                description = "UUID of the current game session"
        )
            UUID sessionId
    ) {
        return new McpResponseDto(true, gameService.getCharacterStatus(sessionId), null);
    }
}
