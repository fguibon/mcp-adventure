
package fr.fguibon.adventure.mcp;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import fr.fguibon.adventure.game.GameService;
import fr.fguibon.adventure.game.LocationInfo;
import fr.fguibon.adventure.game.PlayerStatus;

import java.util.List;

@Component
public class GameMcpTools {

    private final GameService gameService;

    public GameMcpTools(GameService gameService) {
        this.gameService = gameService;
    }

    @McpTool(
        name = "get_player_status",
        description = "Consulte les informations du personnage : "
                + "nom, points de vie, lieu actuel et arme équipée."
    )
    public PlayerStatus getPlayerStatus() {
        return gameService.getPlayerStatus();
    }

    @McpTool(
        name = "get_available_locations",
        description = "Liste les lieux accessibles au joueur "
                + "et fournit leur description."
    )
    public List<LocationInfo> getAvailableLocations() {
        return gameService.getAvailableLocations();
    }

    @McpTool(
        name = "move_player",
        description = "Déplace le personnage vers un lieu accessible. "
                + "Utilise l'identifiant exact d'un lieu retourné "
                + "par get_available_locations."
    )
    public String movePlayer(
            @McpToolParam(
                description = "Identifiant du lieu de destination, "
                        + "par exemple village ou forêt",
                required = true
            )
            String destinationId
    ) {
        return gameService.movePlayer(destinationId);
    }
}
