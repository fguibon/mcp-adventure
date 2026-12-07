package fr.fguibon.adventure.application.exploration;

import java.util.UUID;

import fr.fguibon.adventure.application.exploration.exceptions.LocationNotAccessibleException;
import fr.fguibon.adventure.application.exploration.exceptions.LocationUnknownException;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import org.springframework.stereotype.Service;

import fr.fguibon.adventure.application.world.WorldService;
import fr.fguibon.adventure.domain.exploration.LocationState;
import fr.fguibon.adventure.domain.world.LocationDefinition;

/* Responsible for exploration and player actions.
It also handles hostile-location entry and enemy spawning. */
@Service 
public class ExplorationService {
    private String currentLocation;
    private final WorldService worldService;

    public ExplorationService(WorldService worldService) {
        this.worldService = worldService;
        this.currentLocation = "village";
    }

    public synchronized MoveResult movePlayer(UUID sessionId, String destinationId) throws LocationUnknownException, LocationNotAccessibleException {
        MoveResult moveResult = new MoveResult(currentLocation);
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
            moveResult.stayInLocation();
            throw new LocationNotAccessibleException("This location is not accessible yet.");
        }
        this.currentLocation = location.id();
        moveResult.setCurrentLocationId(this.currentLocation);
        return moveResult;
    }

    public synchronized LocationDefinition getCurrentLocation(UUID sessionId) {
        return worldService.getLocationInformation(currentLocation);
    }

    public synchronized LocationInformation inspectLocation(UUID sessionId) {
        LocationDefinition locationDefinition = getCurrentLocation(sessionId);
        LocationState locationState = new LocationState(true, true);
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
