
package fr.fguibon.adventure.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameServiceTest {

    private GameService gameService;

    @BeforeEach
    void setUp() {
        gameService = new GameService();
    }

    @Test
    void shouldReturnInitialPlayerStatus() {
        PlayerStatus player = gameService.getPlayerStatus();

        assertEquals("Arthur", player.name());
        assertEquals(100, player.health());
        assertEquals(100, player.maxHealth());
        assertEquals("village", player.currentLocation());
        assertEquals("Épée en bois", player.weapon());
    }

    @Test
    void shouldReturnOnlyAccessibleLocations() {
        List<LocationInfo> locations =
                gameService.getAvailableLocations();

        assertEquals(2, locations.size());

        assertTrue(locations.stream()
                .anyMatch(location ->
                        location.id().equals("village")));

        assertTrue(locations.stream()
                .anyMatch(location ->
                        location.id().equals("forest")));

        assertFalse(locations.stream()
                .anyMatch(location ->
                        location.id().equals("cave")));
    }

    @Test
    void shouldMovePlayerToForest() {
        String result = gameService.movePlayer("forest");

        assertTrue(result.contains("Forêt des murmures"));

        assertEquals(
                "forest",
                gameService.getPlayerStatus().currentLocation()
        );
    }

    @Test
    void shouldNotMovePlayerToLockedLocation() {
        String result = gameService.movePlayer("cave");

        assertTrue(result.contains("pas encore accessible"));

        assertEquals(
                "village",
                gameService.getPlayerStatus().currentLocation()
        );
    }

    @Test
    void shouldRejectUnknownLocation() {
        assertThrows(
                IllegalArgumentException.class,
                () -> gameService.movePlayer("castle")
        );

        assertEquals(
                "village",
                gameService.getPlayerStatus().currentLocation()
        );
    }
}
