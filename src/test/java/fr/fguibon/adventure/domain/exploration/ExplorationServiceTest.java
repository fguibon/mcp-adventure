
package fr.fguibon.adventure.domain.exploration;

import fr.fguibon.adventure.domain.exploration.dto.ExplorationLocationDto;
import fr.fguibon.adventure.domain.exploration.dto.ExplorationNpcDto;
import fr.fguibon.adventure.domain.exploration.exceptions.LocationNotAccessibleException;
import fr.fguibon.adventure.domain.world.dto.WorldLocationDto;
import fr.fguibon.adventure.domain.world.dto.WorldReferenceDto;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import fr.fguibon.adventure.domain.game.GameService;
import fr.fguibon.adventure.domain.world.exception.NpcUnknownException;
import fr.fguibon.adventure.domain.character.Character;
import fr.fguibon.adventure.domain.game.GameSession;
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
        when(worldService.getAvailableLocations("village")).thenReturn(List.of(new WorldReferenceDto("forest", "Forest")));
        MoveResult result = explorationService.movePlayer(gameSession.getId(), "forest");

        assertEquals("forest", result.getCurrentLocationId());
    }

    @Test
    void shouldRejectUnknownLocation() throws LocationUnknownException {
        when(gameService.getGameStatus(gameSession.getId())).thenReturn(gameSession);
        when(worldService.getAvailableLocations("village")).thenThrow(new LocationUnknownException("Unknown location : castle"));

        assertThatThrownBy(() -> explorationService.movePlayer(gameSession.getId(), "castle"))
                .isInstanceOf(LocationUnknownException.class)
                .hasMessage("Unknown location : castle");
    }

    @Test
    void shouldInspectLocation() throws LocationUnknownException {
        when(gameService.getGameStatus(gameSession.getId())).thenReturn(gameSession);
        when(worldService.getLocationInformation("village")).thenReturn(
                new WorldLocationDto("village", "Village", "Small village", false, List.of(), List.of(), List.of()));
        ExplorationLocationDto explorationLocationDto = explorationService.inspectLocation(gameSession.getId());

        assertEquals("village", explorationLocationDto.id());
        assertTrue(explorationLocationDto.visited());
        assertTrue(explorationLocationDto.discovered());
    }

    @Test
    void shouldInteractWithNpc() throws NpcUnknownException {
        ExplorationNpcDto response = explorationService.interactWithNpc(gameSession.getId(), "merchant");

        assertEquals("Merchant", response.name());
        assertEquals("merchant", response.id());
    }
}
