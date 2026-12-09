
package fr.fguibon.adventure.application.mcp.tools;

import fr.fguibon.adventure.application.mcp.McpResponseDto;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import fr.fguibon.adventure.domain.game.GameService;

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
}
