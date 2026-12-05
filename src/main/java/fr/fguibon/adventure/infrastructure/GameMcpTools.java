
package fr.fguibon.adventure.infrastructure;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import fr.fguibon.adventure.domain.character.PlayerStatus;
import fr.fguibon.adventure.domain.exploration.LocationInfo;
import fr.fguibon.adventure.domain.game.GameService;

import java.util.List;

@Component
public class GameMcpTools {

    private final GameService gameService;

    public GameMcpTools(GameService gameService) {
        this.gameService = gameService;
    }

    @McpTool(
        name = "get_player_status",
        description = "Browse the player information : "
                + "name, health, current location and equipped e."
    )
    public PlayerStatus getPlayerStatus() {
        return gameService.getPlayerStatus();
    }

    @McpTool(
        name = "get_available_locations",
        description = "List the accessible locations for the player "
                + "with their description."
    )
    public List<LocationInfo> getAvailableLocations() {
        return gameService.getAvailableLocations();
    }

    @McpTool(
        name = "move_player",
        description = "Move player to an accessible location using an ID that correspond to the 'id' field in get_available_locations."
    )
    public String movePlayer(
            @McpToolParam(
                description = "English lowercase location ID (e.g., 'forest', 'village')",
                required = true
            )
            String locationId
    ) {
        return gameService.movePlayer(locationId);
    }
}
