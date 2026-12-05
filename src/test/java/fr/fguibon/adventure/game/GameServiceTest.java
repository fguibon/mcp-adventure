
package fr.fguibon.adventure.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.fguibon.adventure.domain.character.PlayerStatus;
import fr.fguibon.adventure.domain.exploration.LocationInfo;
import fr.fguibon.adventure.domain.game.GameService;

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
        assertEquals("Wooden Sword", player.weapon());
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

        assertTrue(result.contains("Wolf Forest"));

        assertEquals(
                "forest",
                gameService.getPlayerStatus().currentLocation()
        );
    }

    @Test
    void shouldNotMovePlayerToLockedLocation() {
        String result = gameService.movePlayer("cave");

        assertEquals(result, "This location is not accessible yet.");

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
