
package fr.fguibon.adventure.adapters.tools;

import fr.fguibon.adventure.adapters.McpResponseDto;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import fr.fguibon.adventure.application.world.WorldService;

import java.util.UUID;

@Component
public class WorldMcpTools {

    private final WorldService worldService;

    public WorldMcpTools(WorldService worldService) {
        this.worldService = worldService;
    }


    @McpTool(
        name = "get_available_locations",
        description = "List the accessible locations for the current session "
                + "with their description."
    )
    public McpResponseDto getAvailableLocations(UUID sessionId) {
        return new McpResponseDto(true, worldService.getAvailableLocations(sessionId), null);
    }
}
