package fr.fguibon.adventure.domain.exploration;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import fr.fguibon.adventure.domain.exploration.exceptions.LocationNotAccessibleException;
import fr.fguibon.adventure.domain.world.ExitDefinition;
import fr.fguibon.adventure.domain.world.dto.WorldLocationDefinitionDto;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import fr.fguibon.adventure.domain.game.GameService;
import fr.fguibon.adventure.domain.world.exception.NpcUnknownException;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import org.springframework.stereotype.Service;

import fr.fguibon.adventure.domain.world.WorldService;
import fr.fguibon.adventure.domain.world.LocationDefinition;

/* Responsible for exploration and player actions.
It also handles hostile-location entry and enemy spawning. */
@Service 
public class ExplorationService {
    private final WorldService worldService;
    private final GameService gameService;

    public ExplorationService(WorldService worldService, GameService gameService) {
        this.worldService = worldService;
        this.gameService = gameService;
    }

    public synchronized MoveResult movePlayer(UUID sessionId, String destinationId) throws LocationUnknownException, LocationNotAccessibleException {
        MoveResult moveResult = new MoveResult();
        GameSession gameSession = gameService.getGameStatus(sessionId);
        List<ExitDefinition> exitDefinitions = worldService.getAvailableLocations(gameSession.getCurrentLocationId());

        ExitDefinition exitDefinition = exitDefinitions.stream()
                .filter(ex -> ex.id().equals(destinationId))
                .findFirst()
                .orElseThrow();

        gameService.setLocation(sessionId, exitDefinition.id());
        moveResult.setCurrentLocationId(exitDefinition.id());
        return moveResult;
    }

    public synchronized LocationInformation inspectLocation(UUID sessionId) throws LocationUnknownException {
        GameSession gameStatus = gameService.getGameStatus(sessionId);
        WorldLocationDefinitionDto locationDefinition = worldService.getLocationInformation(gameStatus.getCurrentLocationId());
        LocationState locationState = gameStatus.getLocationStates().getLast();
        return new LocationInformation(
                locationDefinition.id(),
                locationDefinition.name(),
                locationDefinition.description(),
                locationDefinition.hostile(),
                locationState.isAccessible(),
                locationState.isVisited(),
                locationState.isDiscovered(),
                locationState.getTriggeredEvents(),
                locationState.getSpawnedEnemies()
        );
    }

    public synchronized NpcDefinition interactWithNpc(UUID sessionId, String npcId) throws NpcUnknownException {
        /* Handle basic NPC interaction */
        return worldService.getNpcDefinition(npcId);
    }

}
