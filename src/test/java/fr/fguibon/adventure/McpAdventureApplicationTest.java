
package fr.fguibon.adventure;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.fguibon.adventure.infrastructure.GameMcpTools;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class MpcAdventureApplicationTest {

    @Autowired
    private GameMcpTools gameMcpTools;

    @Test
    void shouldStartApplicationAndRegisterGameTools() {
        assertNotNull(gameMcpTools);
        assertNotNull(gameMcpTools.getPlayerStatus());
        assertNotNull(gameMcpTools.getAvailableLocations());
    }
}
