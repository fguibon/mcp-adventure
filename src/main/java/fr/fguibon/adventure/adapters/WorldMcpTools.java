
package fr.fguibon.adventure.adapters;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import fr.fguibon.adventure.application.world.WorldService;
import fr.fguibon.adventure.domain.world.LocationDefinition;

import java.util.List;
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
    public List<LocationDefinition> getAvailableLocations(UUID sessionId) {
        return worldService.getAvailableLocations(sessionId);
    }
}
