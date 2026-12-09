package fr.fguibon.adventure.application.mcp.resources;

import fr.fguibon.adventure.domain.game.GameService;
import fr.fguibon.adventure.domain.character.Character;
import fr.fguibon.adventure.domain.exploration.LocationState;
import fr.fguibon.adventure.domain.game.GameSession;
import io.modelcontextprotocol.spec.McpSchema;
import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class GameMcpResources {
    private final GameService gameService;

    public GameMcpResources(GameService gameService) {
        this.gameService = gameService;
    }

    @McpResource(
            uri = "game://{sessionId}/status",
            name = "Game Status",
            title = "Status of the game",
            description = "Exposes the complete status of the current game session")
    public McpSchema.ReadResourceResult getGameStatus(String sessionId) {
        GameSession gameSession = gameService.getGameStatus(UUID.fromString(sessionId));
        return McpSchema.ReadResourceResult.builder(List.of(
                McpSchema.TextResourceContents.builder(
                        "game://%s/status".formatted(sessionId),
                        gameSession.toString()).mimeType("application/json").build()
        )).build();
    }

    @McpResource(
            uri = "game://{sessionId}/character",
            name = "Player Status",
            title = "Status of the player character",
            description = "Exposes the complete status of the player character")
    public McpSchema.ReadResourceResult getCharacterStatus(String sessionId) {
        Character characterStatus = gameService.getCharacterStatus(UUID.fromString(sessionId));
        return McpSchema.ReadResourceResult.builder(List.of(
                McpSchema.TextResourceContents.builder(
                        "game://%s/character".formatted(sessionId),
                        characterStatus.toString()).mimeType("application/json").build()
        )).build();
    }

    @McpResource(
            uri = "game://{sessionId}/location",
            name = "Status",
            title = "Status of the location",
            description = "Exposes the complete status of the current location the player is in")
    public McpSchema.ReadResourceResult getLocationStatus(String sessionId) {
        LocationState location = gameService.getLocationStatus(UUID.fromString(sessionId));
        return McpSchema.ReadResourceResult.builder(List.of(
                McpSchema.TextResourceContents.builder(
                        "game://%s/location".formatted(sessionId),
                        String.valueOf(location)).mimeType("application/json").build()
        )).build();
    }

}


