package fr.fguibon.adventure.application.exploration;

import java.util.UUID;

import fr.fguibon.adventure.application.exploration.exceptions.LocationNotAccessibleException;
import fr.fguibon.adventure.application.exploration.exceptions.LocationUnknownException;
import fr.fguibon.adventure.application.game.GameService;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import org.springframework.stereotype.Service;

import fr.fguibon.adventure.application.world.WorldService;
import fr.fguibon.adventure.domain.exploration.LocationState;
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
        LocationDefinition location = worldService.getAvailableLocations(sessionId)
                .stream()
                .filter(loc -> loc.id().equals(destinationId))
                .findFirst()
                .orElseThrow(() ->
                        new LocationUnknownException(
                                "Unknown location : " + destinationId
                        )
                );

        if (!location.accessible()) {
            throw new LocationNotAccessibleException("This location is not accessible yet.");
        }
        gameService.setLocation(sessionId, location.id());
        moveResult.setCurrentLocationId(location.id());
        return moveResult;
    }

    public synchronized LocationInformation inspectLocation(UUID sessionId) {
        GameSession gameStatus = gameService.getGameStatus(sessionId);
        LocationDefinition locationDefinition = worldService.getLocationInformation(gameStatus.getCurrentLocationId());
        LocationState locationState = gameStatus.getLocationStates().getLast();
        return new LocationInformation(
                locationDefinition.id(),
                locationDefinition.name(),
                locationDefinition.description(),
                locationDefinition.accessible(),
                locationDefinition.hostile(),
                locationState.isVisited(),
                locationState.isDiscovered(),
                locationState.getTriggeredEvents(),
                locationState.getSpawnedEnemies()
        );
    }

    public synchronized NpcDefinition interactWithNpc(UUID sessionId, String npcId) {
        /* Handle basic NPC interaction */
        return worldService.getNpcDefinition(npcId);
    }

}
