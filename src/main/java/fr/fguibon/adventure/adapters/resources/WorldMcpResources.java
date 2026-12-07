package fr.fguibon.adventure.adapters.resources;

import fr.fguibon.adventure.application.world.WorldService;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.domain.world.LocationDefinition;
import fr.fguibon.adventure.domain.world.WorldDefinition;
import io.modelcontextprotocol.spec.McpSchema;
import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WorldMcpResources {
    private final WorldService worldService;

    public WorldMcpResources(WorldService worldService) {
        this.worldService = worldService;
    }

    @McpResource(
            uri = "world://map",
            name = "Map",
            title = "Map of the world",
            description = "Exposes the static world map as JSON, including location IDs, names and directional connections")
    public McpSchema.ReadResourceResult getWorldMap() {
        WorldDefinition worldDefinition = worldService.getWorldMap();
        return McpSchema.ReadResourceResult.builder(List.of(
                McpSchema.TextResourceContents.builder(
                        "world://map",
                        worldDefinition.toString()).mimeType("application/json").build()
        )).build();
    }

    @McpResource(
            uri = "world://locations/{locationId}",
            name = "Location Details",
            title = "Information specific to the location",
            description = "Exposes the static information about a specific location, its description, npcs and potential enemies")
    public McpSchema.ReadResourceResult getLocationDetails(String locationId) {
        LocationDefinition locationDefinition = worldService.getLocationInformation(locationId);
        return McpSchema.ReadResourceResult.builder(List.of(
                McpSchema.TextResourceContents.builder(
                        "world://locations/%s".formatted(locationId),
                        locationDefinition.toString()).mimeType("application/json").build()
        )).build();
    }

    @McpResource(
            uri = "world://npcs/{npcId}",
            name = "NPC Details",
            title = "Information specific to the NPC",
            description = "Exposes the static information about a specific NPC, its id, name and description")
    public McpSchema.ReadResourceResult getNpcDetails(String npcId) {
        NpcDefinition npcDefinition = worldService.getNpcDefinition(npcId);
        return McpSchema.ReadResourceResult.builder(List.of(
                McpSchema.TextResourceContents.builder(
                        "world://npcs/%s".formatted(npcId),
                        npcDefinition.toString()).mimeType("application/json").build()
        )).build();
    }
}


