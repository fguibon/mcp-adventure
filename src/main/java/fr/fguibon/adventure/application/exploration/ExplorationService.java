package fr.fguibon.adventure.application.exploration;

import java.util.UUID;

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

    public synchronized MoveResult movePlayer(UUID sessionId, String destinationId) {
        MoveResult moveResult = new MoveResult(currentLocation);
        LocationDefinition location = worldService.getAvailableLocations(sessionId)
                .stream()
                .filter(loc -> loc.id().equals(destinationId))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unknown location : " + destinationId
                        )
                );

        if (!location.accessible()) {
            moveResult.stayInLocation("This location is not accessible yet.");
            return moveResult;
        }
        this.currentLocation = location.id();
        moveResult.setReason("You arrived at "+ location.name());
        moveResult.setCurrentLocationId(this.currentLocation);
        return moveResult;
    }

    public synchronized LocationDefinition getCurrentLocation(UUID sessionId) {
        return worldService.getLocationInformation(currentLocation);
    }

    public synchronized LocationState inspectLocation(UUID sessionId) {
        /* Enemy spawning and other events */
        return new LocationState(true, true);
    }

    public synchronized String interactWithNpc(UUID sessionId, String npcId) {
        /* Handle basic NPC interaction */
        return "Coucou";
    }

}
