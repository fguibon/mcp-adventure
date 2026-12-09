
package fr.fguibon.adventure.domain.exploration;

import fr.fguibon.adventure.domain.exploration.exceptions.LocationNotAccessibleException;
import fr.fguibon.adventure.domain.world.dto.WorldLocationDefinitionDto;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import fr.fguibon.adventure.domain.game.GameService;
import fr.fguibon.adventure.domain.world.exception.NpcUnknownException;
import fr.fguibon.adventure.domain.character.Character;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.fixtures.WorldFixtures;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import fr.fguibon.adventure.domain.world.WorldService;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExplorationServiceTest {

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
        when(gameService.getGameStatus(gameSession.getId())).thenReturn(gameSession);
        when(worldService.getAvailableLocations("village")).thenReturn(List.of(WorldFixtures.EXIT_DEFINITION));
        MoveResult result = explorationService.movePlayer(gameSession.getId(), "forest");

        assertEquals("forest", result.getCurrentLocationId());
    }

    @Test
    void shouldNotMovePlayerToLockedLocation() throws LocationUnknownException {
        when(gameService.getGameStatus(gameSession.getId())).thenReturn(gameSession);
        when(worldService.getAvailableLocations("village")).thenReturn(List.of(WorldFixtures.EXIT_DEFINITION));
        assertThatThrownBy(() -> explorationService.movePlayer(gameSession.getId(), "cave"))
                .isInstanceOf(LocationNotAccessibleException.class)
                .hasMessage("This location is not accessible yet.");
    }

    @Test
    void shouldRejectUnknownLocation() throws LocationUnknownException {
        when(gameService.getGameStatus(gameSession.getId())).thenReturn(gameSession);
        when(worldService.getLocationInformation("castle")).thenThrow(new LocationUnknownException("Unknown location : castle"));

        assertThatThrownBy(() -> explorationService.movePlayer(gameSession.getId(), "castle"))
                .isInstanceOf(LocationUnknownException.class)
                .hasMessage("Unknown location : castle");
    }

    @Test
    void shouldInspectLocation() throws LocationUnknownException {
        when(gameService.getGameStatus(gameSession.getId())).thenReturn(gameSession);
        when(worldService.getLocationInformation("village")).thenReturn(
                new WorldLocationDefinitionDto("village", "Village", "Small village", false, List.of(), List.of(), List.of()));
        LocationInformation locationInformation = explorationService.inspectLocation(gameSession.getId());

        assertEquals("village", locationInformation.id());
        assertTrue(locationInformation.visited());
        assertTrue(locationInformation.discovered());
    }

    @Test
    void shouldInteractWithNpc() throws NpcUnknownException {
        when(worldService.getNpcDefinition("merchant")).thenReturn(WorldFixtures.NPC_DEFINITION);
        NpcDefinition response = explorationService.interactWithNpc(gameSession.getId(), "merchant");

        assertEquals("Alfred", response.getName());
        assertEquals("merchant", response.getId());
    }
}
