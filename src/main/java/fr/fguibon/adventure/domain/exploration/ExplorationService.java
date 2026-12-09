package fr.fguibon.adventure.domain.exploration;

import java.util.List;
import java.util.UUID;

import fr.fguibon.adventure.domain.exploration.dto.ExplorationLocationDto;
import fr.fguibon.adventure.domain.exploration.dto.ExplorationNpcDto;
import fr.fguibon.adventure.domain.exploration.exceptions.LocationNotAccessibleException;
import fr.fguibon.adventure.domain.world.dto.WorldLocationDto;
import fr.fguibon.adventure.domain.world.dto.WorldNpcDto;
import fr.fguibon.adventure.domain.world.dto.WorldReferenceDto;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import fr.fguibon.adventure.domain.game.GameService;
import fr.fguibon.adventure.domain.world.exception.NpcUnknownException;
import fr.fguibon.adventure.domain.game.GameSession;
import org.springframework.stereotype.Service;

import fr.fguibon.adventure.domain.world.WorldService;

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
        List<WorldReferenceDto> exitDefinitions = worldService.getAvailableLocations(gameSession.getCurrentLocationId());

        WorldReferenceDto exitDefinition = exitDefinitions.stream()
                .filter(ex -> ex.id().equals(destinationId))
                .findFirst()
                .orElseThrow(() -> new LocationUnknownException("Unknown location : %s".formatted(destinationId)));

        gameService.setLocation(sessionId, exitDefinition.id());
        moveResult.setCurrentLocationId(exitDefinition.id());
        return moveResult;
    }

    public synchronized ExplorationLocationDto inspectLocation(UUID sessionId) throws LocationUnknownException {
        GameSession gameStatus = gameService.getGameStatus(sessionId);
        WorldLocationDto locationDefinition = worldService.getLocationInformation(gameStatus.getCurrentLocationId());
        LocationState locationState = gameStatus.getLocationStates().getLast();
        return new ExplorationLocationDto(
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

    public synchronized ExplorationNpcDto interactWithNpc(UUID sessionId, String npcId) {
        /* Handle basic NPC interaction */
        return new ExplorationNpcDto(npcId, "Merchant");
    }

}
