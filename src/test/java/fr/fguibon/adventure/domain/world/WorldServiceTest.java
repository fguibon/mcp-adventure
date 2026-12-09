package fr.fguibon.adventure.domain.world;

import fr.fguibon.adventure.domain.world.dto.WorldDto;
import fr.fguibon.adventure.domain.world.dto.WorldLocationDto;
import fr.fguibon.adventure.domain.world.dto.WorldNpcDto;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import fr.fguibon.adventure.domain.world.exception.NpcUnknownException;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.fixtures.WorldFixtures;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WorldServiceTest {

    @Mock
    private WorldAdapter worldAdapter;
    @InjectMocks
    private WorldService worldService;

    @Test
    void shouldReturnWorldMap() {
        when(worldAdapter.getMap()).thenReturn(WorldFixtures.WORLD_DEFINITION);
        WorldDto worldMap = worldService.getWorldMap();

        assertNotNull(worldMap);
    }

    @Test
    void shouldReturnLocationInformation() throws LocationUnknownException {
        when(worldAdapter.getLocation("forest")).thenReturn(Optional.of(WorldFixtures.FOREST_DEFINITION));
        WorldLocationDto location = worldService.getLocationInformation("forest");

        assertEquals("forest", location.id());
        assertEquals("Wolf Forest", location.name());
        assertEquals("Dark forest with wolfs roaming around.", location.description());
        assertTrue(location.hostile());
    }

    @Test
    void shouldThrowWhenLocationIsUnknown() {
        assertThrows(
                LocationUnknownException.class,
                () -> worldService.getLocationInformation("castle")
        );
    }

    @Test
    void shouldReturnNpcDefinition() throws NpcUnknownException {
        when(worldAdapter.getNpc("merchant")).thenReturn(Optional.of(WorldFixtures.NPC_DEFINITION));
        WorldNpcDto worldNpcDto = worldService.getNpcDefinition("merchant");

        assertEquals("merchant", worldNpcDto.id());
        assertEquals("Alfred", worldNpcDto.name());
        assertEquals("He sells basic potions", worldNpcDto.description());
        assertEquals("village", worldNpcDto.locationId());
    }
}
