
package fr.fguibon.adventure.application.exploration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import fr.fguibon.adventure.application.world.WorldService;
import fr.fguibon.adventure.domain.exploration.LocationState;
import fr.fguibon.adventure.domain.world.LocationDefinition;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExplorationServiceTest {

    private final List<LocationDefinition> locations = List.of(
            new LocationDefinition(
                    "village",
                    "Starter Village",
                    "Small village surrounded by mountains.",
                    true,
                    false
            ),
            new LocationDefinition(
                    "forest",
                    "Wolf Forest",
                    "Dark forest with wolfs roaming around.",
                    true,
                    true
            ),
            new LocationDefinition(
                    "cave",
                    "Forgotten Cave",
                    "Mysterious cave.",
                    false,
                    true
            )
    );

    @Mock
    private WorldService worldService;
    @InjectMocks
    private ExplorationService explorationService;
    private final UUID sessionId = UUID.randomUUID();

    private LocationDefinition village() {
        return new LocationDefinition(
                "village",
                "Starter Village",
                "Small village surrounded by mountains.",
                true,
                false
        );
    }

    @Test
    void shouldMovePlayerToForest() {
        when(worldService.getAvailableLocations(sessionId)).thenReturn(locations);
        MoveResult result = explorationService.movePlayer(sessionId, "forest");

        assertTrue(result.isSuccess());
        assertEquals("forest", result.getCurrentLocationId());
        assertEquals("You arrived at Wolf Forest", result.getReason());
    }

    @Test
    void shouldNotMovePlayerToLockedLocation() {
        when(worldService.getAvailableLocations(sessionId)).thenReturn(locations);
        MoveResult result = explorationService.movePlayer(sessionId, "cave");

        assertFalse(result.isSuccess());
        assertEquals("village", result.getCurrentLocationId());
        assertEquals("This location is not accessible yet.", result.getReason());
    }

    @Test
    void shouldRejectUnknownLocation() {
        when(worldService.getAvailableLocations(sessionId)).thenReturn(locations);
        when(worldService.getLocationInformation("village")).thenReturn(village());
        assertThrows(
                IllegalArgumentException.class,
                () -> explorationService.movePlayer(sessionId, "castle")
        );

        assertEquals("village", explorationService.getCurrentLocation(sessionId).id());
    }

    @Test
    void shouldReturnCurrentLocation() {
        when(worldService.getLocationInformation("village")).thenReturn(village());

        LocationDefinition current = explorationService.getCurrentLocation(sessionId);

        assertEquals("village", current.id());
        assertEquals("Starter Village", current.name());
    }

    @Test
    void shouldInspectLocation() {
        LocationState state = explorationService.inspectLocation(sessionId);

        assertTrue(state.isVisited());
        assertTrue(state.isDiscovered());
    }

    @Test
    void shouldInteractWithNpc() {
        String response = explorationService.interactWithNpc(sessionId, "merchant");

        assertEquals("Coucou", response);
    }
}
