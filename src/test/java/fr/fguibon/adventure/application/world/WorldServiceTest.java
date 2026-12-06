package fr.fguibon.adventure.application.world;

import org.junit.jupiter.api.Test;

import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.domain.world.LocationDefinition;
import fr.fguibon.adventure.domain.world.WorldDefinition;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class WorldServiceTest {

    private final WorldService worldService = new WorldService();
    private final UUID sessionId = UUID.randomUUID();

    @Test
    void shouldReturnOnlyAccessibleLocations() {
        List<LocationDefinition> locations =
                worldService.getAvailableLocations(sessionId);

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
    void shouldReturnWorldMap() {
        WorldDefinition worldMap = worldService.getWorldMap();

        assertNotNull(worldMap);
    }

    @Test
    void shouldReturnLocationInformation() {
        LocationDefinition location = worldService.getLocationInformation("forest");

        assertEquals("forest", location.id());
        assertEquals("Wolf Forest", location.name());
        assertEquals("Dark forest with wolfs roaming around.", location.description());
        assertTrue(location.accessible());
        assertTrue(location.hostile());
    }

    @Test
    void shouldThrowWhenLocationIsUnknown() {
        assertThrows(
                NoSuchElementException.class,
                () -> worldService.getLocationInformation("castle")
        );
    }

    @Test
    void shouldReturnNpcDefinition() {
        NpcDefinition npc = worldService.getNpcDefinition("merchant");

        assertEquals("merchant", npc.id());
        assertEquals("Alfred", npc.name());
        assertEquals("He sells basic potions", npc.description());
        assertEquals("village", npc.locationId());
    }
}
