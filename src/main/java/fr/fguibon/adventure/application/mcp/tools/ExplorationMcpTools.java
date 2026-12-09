package fr.fguibon.adventure.application.mcp.tools;

import java.util.UUID;

import fr.fguibon.adventure.application.mcp.ErrorCodeDto;
import fr.fguibon.adventure.application.mcp.ErrorDto;
import fr.fguibon.adventure.application.mcp.McpResponseDto;
import fr.fguibon.adventure.domain.exploration.exceptions.LocationNotAccessibleException;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import fr.fguibon.adventure.domain.world.exception.NpcUnknownException;
import org.jspecify.annotations.NonNull;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import fr.fguibon.adventure.domain.exploration.ExplorationService;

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
    public McpResponseDto movePlayer(
            @McpToolParam(
                description = "UUID of the current game session"
            )
            UUID sessionId,
            @McpToolParam(
                description = "English lowercase location ID (e.g., 'forest', 'village')"
            )
            String locationId
    ) {
        try {
            return new McpResponseDto(true, explorationService.movePlayer(sessionId, locationId), null);
        } catch (LocationUnknownException e) {
            return createMcpResponseDto(e, ErrorCodeDto.INVALID_DESTINATION);
        } catch (LocationNotAccessibleException e) {
            return createMcpResponseDto(e, ErrorCodeDto.LOCATION_NOT_ACCESSIBLE);
        }
    }

    @McpTool(
        name = "inspect_location",
        description = "Gives details about the current location and may trigger events"
    )
    public McpResponseDto inspectLocation(
            @McpToolParam(
                description = "UUID of the current game session"
            )
            UUID sessionId
    ) throws LocationUnknownException {
        return new McpResponseDto(true, explorationService.inspectLocation(sessionId), null);
    }

    @McpTool(
            name = "interact_with_npc",
            description = "Simple interaction with an NPC"
    )
    public McpResponseDto interactWithNpc(
            @McpToolParam(
                    description = "UUID of the current game session"
            )
            UUID sessionId,
            @McpToolParam(
                    description = "Id of the NPC to talk to"
            )
            String npcId,
            @McpToolParam(
                    description = "Optional message to send to the NPC",
                    required = false
            )
            String message
    ) throws NpcUnknownException {
        return new McpResponseDto(true, explorationService.interactWithNpc(sessionId, npcId), null);
    }

    private static @NonNull McpResponseDto createMcpResponseDto(Exception e, ErrorCodeDto errorCodeDto) {
        return new McpResponseDto(false, null, new ErrorDto(errorCodeDto, e.getMessage()));
    }

}
