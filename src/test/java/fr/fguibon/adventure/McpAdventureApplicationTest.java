
package fr.fguibon.adventure;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.fguibon.adventure.adapters.GameMcpTools;
import fr.fguibon.adventure.adapters.WorldMcpTools;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.game.GameSessionRepository;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class MpcAdventureApplicationTest {
    @Autowired
    private GameSessionRepository gameSessionRepository;

    @Autowired
    private GameMcpTools gameMcpTools;

    @Autowired 
    private WorldMcpTools worldMcpTools;

    @Test
    void shouldStartApplicationAndRegisterGameTools() {
        assertNotNull(gameMcpTools);
        GameSession game = gameMcpTools.startNewGame();
        assertNotNull(game);
        assertNotNull(gameMcpTools.getCharacterStatus(game.getId()));
        assertNotNull(worldMcpTools.getAvailableLocations(game.getId()));
    }
}
