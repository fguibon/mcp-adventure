package fr.fguibon.adventure.domain.world;

import fr.fguibon.adventure.domain.world.WorldService;
import fr.fguibon.adventure.domain.world.dto.WorldDefinitionDto;
import fr.fguibon.adventure.domain.world.dto.WorldLocationDefinitionDto;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import fr.fguibon.adventure.domain.world.exception.NpcUnknownException;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.domain.world.ExitDefinition;
import fr.fguibon.adventure.domain.world.WorldAdapter;
import fr.fguibon.adventure.fixtures.WorldFixtures;
import org.junit.jupiter.api.Test;
import fr.fguibon.adventure.domain.world.LocationDefinition;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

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
        WorldDefinitionDto worldMap = worldService.getWorldMap();

        assertNotNull(worldMap);
    }

    @Test
    void shouldReturnLocationInformation() throws LocationUnknownException {
        when(worldAdapter.getLocation("forest")).thenReturn(Optional.of(WorldFixtures.FOREST_DEFINITION));
        WorldLocationDefinitionDto location = worldService.getLocationInformation("forest");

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
        NpcDefinition npcDefinition = worldService.getNpcDefinition("merchant");

        assertEquals("merchant", npcDefinition.getId());
        assertEquals("Alfred", npcDefinition.getName());
        assertEquals("He sells basic potions", npcDefinition.description());
        assertEquals("village", npcDefinition.locationId());
    }
}
