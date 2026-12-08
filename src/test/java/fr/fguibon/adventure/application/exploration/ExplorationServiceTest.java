
package fr.fguibon.adventure.application.exploration;

import fr.fguibon.adventure.application.exploration.exceptions.LocationNotAccessibleException;
import fr.fguibon.adventure.application.exploration.exceptions.LocationUnknownException;
import fr.fguibon.adventure.application.game.GameService;
import fr.fguibon.adventure.domain.character.Character;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import fr.fguibon.adventure.application.world.WorldService;
import fr.fguibon.adventure.domain.world.LocationDefinition;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExplorationServiceTest {
    private final NpcDefinition npcDefinition = new NpcDefinition("merchant", "Alfred", 50, 500, "He sells basic potions", "village");

    private final LocationDefinition villageDefinition = new LocationDefinition(
                "village",
                "Starter Village",
                "Small village surrounded by mountains.",
                true,
                false,
                List.of(npcDefinition.shortDefinition()), List.of(),List.of() );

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

    private GameSession gameSession;

    @Mock
    private WorldService worldService;
    @Mock
    private GameService gameService;
    @InjectMocks
    private ExplorationService explorationService;

    @BeforeEach
    void setUp() {
        String currentLocation = "village";
        gameSession = new GameSession(new Character(
                "player",
                "Arthur",
                1,
                100,
                100,
                "Wooden Sword"
        ), currentLocation);
    }

    @Test
    void shouldMovePlayerToForest() throws LocationNotAccessibleException, LocationUnknownException {
        when(worldService.getAvailableLocations(gameSession.getId())).thenReturn(locations);
        MoveResult result = explorationService.movePlayer(gameSession.getId(), "forest");

        assertEquals("forest", result.getCurrentLocationId());
    }

    @Test
    void shouldNotMovePlayerToLockedLocation() throws LocationUnknownException {
        when(worldService.getAvailableLocations(gameSession.getId())).thenReturn(locations);
        assertThatThrownBy(() -> explorationService.movePlayer(gameSession.getId(), "cave"))
                .isInstanceOf(LocationNotAccessibleException.class)
                .hasMessage("This location is not accessible yet.");
    }

    @Test
    void shouldRejectUnknownLocation() {
        when(worldService.getAvailableLocations(gameSession.getId())).thenReturn(locations);

        assertThatThrownBy(() -> explorationService.movePlayer(gameSession.getId(), "castle"))
                .isInstanceOf(LocationUnknownException.class)
                .hasMessage("Unknown location : castle");
    }

    @Test
    void shouldInspectLocation() {
        when(gameService.getGameStatus(gameSession.getId())).thenReturn(gameSession);
        when(worldService.getLocationInformation("village")).thenReturn(villageDefinition);
        LocationInformation locationInformation = explorationService.inspectLocation(gameSession.getId());

        assertEquals("village", locationInformation.id());
        assertTrue(locationInformation.visited());
        assertTrue(locationInformation.discovered());
    }

    @Test
    void shouldInteractWithNpc() {
        when(worldService.getNpcDefinition("merchant")).thenReturn(npcDefinition);
        NpcDefinition response = explorationService.interactWithNpc(gameSession.getId(), "merchant");

        assertEquals("Alfred", response.getName());
        assertEquals("merchant", response.getId());
    }
}
