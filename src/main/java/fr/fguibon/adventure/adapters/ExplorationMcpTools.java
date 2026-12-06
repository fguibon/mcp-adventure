package fr.fguibon.adventure.adapters;

import java.util.UUID;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import fr.fguibon.adventure.application.exploration.ExplorationService;
import fr.fguibon.adventure.application.exploration.MoveResult;

@Component 
public class ExplorationMcpTools {
    private final ExplorationService explorationService;

    public ExplorationMcpTools(ExplorationService explorationService) {
        this.explorationService = explorationService;
    }

    @McpTool(
        name = "move_player",
        description = "Move player to an accessible location using an ID "
        + "that correspond to the 'id' field in get_available_locations."
        + "the request must also contain the sessionId of the current game session"
        + "it returns the current location of the player as well as text describing the result"
    )
    public MoveResult movePlayer(
            @McpToolParam(
                description = "UUID of the current game session",
                required = true
            )
            UUID sessionId,
            @McpToolParam(
                description = "English lowercase location ID (e.g., 'forest', 'village')",
                required = true
            )
            String locationId
    ) {
        return explorationService.movePlayer(sessionId, locationId);
    }
}
