
package fr.fguibon.adventure.application.exploration;

import fr.fguibon.adventure.application.exploration.exceptions.LocationNotAccessibleException;
import fr.fguibon.adventure.application.exploration.exceptions.LocationUnknownException;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import fr.fguibon.adventure.application.world.WorldService;
import fr.fguibon.adventure.domain.world.LocationDefinition;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExplorationServiceTest {
    private final NpcDefinition npcDefinition = new NpcDefinition("merchant", "Alfred", "He sells basic potions", "village", "Hello traveler");

    private final LocationDefinition villageDefinition = new LocationDefinition(
                "village",
                "Starter Village",
                "Small village surrounded by mountains.",
                true,
                false,
                List.of(npcDefinition), List.of(),List.of() );

    private final List<LocationDefinition> locations = List.of(
            villageDefinition,
            new LocationDefinition(
                    "forest",
                    "Wolf Forest",
                    "Dark forest with wolfs roaming around.",
                    true,
                    true,
                    List.of(), List.of(),List.of() ),
            new LocationDefinition(
                    "cave",
                    "Forgotten Cave",
                    "Mysterious cave.",
                    false,
                    true,
                    List.of(), List.of(), List.of())
    );
    @Mock
    private WorldService worldService;
    @InjectMocks
    private ExplorationService explorationService;

    private final UUID sessionId = UUID.randomUUID();

    @Test
    void shouldMovePlayerToForest() throws LocationNotAccessibleException, LocationUnknownException {
        when(worldService.getAvailableLocations(sessionId)).thenReturn(locations);
        MoveResult result = explorationService.movePlayer(sessionId, "forest");

        assertTrue(result.isSuccess());
        assertEquals("forest", result.getCurrentLocationId());
    }

    @Test
    void shouldNotMovePlayerToLockedLocation() throws LocationNotAccessibleException, LocationUnknownException {
        when(worldService.getAvailableLocations(sessionId)).thenReturn(locations);
        assertThatThrownBy(() -> explorationService.movePlayer(sessionId, "cave"))
                .isInstanceOf(LocationNotAccessibleException.class)
                .hasMessage("This location is not accessible yet.");
    }

    @Test
    void shouldRejectUnknownLocation() {
        when(worldService.getAvailableLocations(sessionId)).thenReturn(locations);
        when(worldService.getLocationInformation("village")).thenReturn(villageDefinition);

        assertThatThrownBy(() -> explorationService.movePlayer(sessionId, "castle"))
                .isInstanceOf(LocationUnknownException.class)
                .hasMessage("Unknown location : castle");

        assertEquals("village", explorationService.getCurrentLocation(sessionId).id());
    }

    @Test
    void shouldReturnCurrentLocation() {
        when(worldService.getLocationInformation("village")).thenReturn(villageDefinition);

        LocationDefinition current = explorationService.getCurrentLocation(sessionId);

        assertEquals("village", current.id());
        assertEquals("Starter Village", current.name());
    }

    @Test
    void shouldInspectLocation() {
        when(worldService.getLocationInformation("village")).thenReturn(villageDefinition);
        LocationInformation locationInformation = explorationService.inspectLocation(sessionId);

        assertEquals("village", locationInformation.id());
        assertTrue(locationInformation.visited());
        assertTrue(locationInformation.discovered());
    }

    @Test
    void shouldInteractWithNpc() {
        when(worldService.getNpcDefinition("merchant")).thenReturn(npcDefinition);
        NpcDefinition response = explorationService.interactWithNpc(sessionId, "merchant");

        assertEquals("Hello traveler", response.message());
        assertEquals("merchant", response.id());
    }
}
