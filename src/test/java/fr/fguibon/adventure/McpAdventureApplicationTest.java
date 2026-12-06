
package fr.fguibon.adventure;

import fr.fguibon.adventure.adapters.ExplorationMcpTools;
import fr.fguibon.adventure.application.exploration.MoveResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.fguibon.adventure.adapters.GameMcpTools;
import fr.fguibon.adventure.adapters.WorldMcpTools;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.game.GameSessionAdapter;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class MpcAdventureApplicationTest {
    @Autowired
    private GameSessionAdapter gameSessionAdapter;

    @Autowired
    private GameMcpTools gameMcpTools;

    @Autowired 
    private WorldMcpTools worldMcpTools;

    @Autowired
    private ExplorationMcpTools explorationMcpTools;

    @Test
    void shouldStartApplicationAndRegisterGameTools() {
        assertNotNull(gameMcpTools);
        GameSession game = gameMcpTools.startNewGame("Lara");
        assertNotNull(game);
        assertEquals(
                explorationMcpTools.movePlayer(game.getId(), "forest"),
                new MoveResult("village", "forest", "You have arrived at Wolf Forest",
                        List.of(), List.of()
                ));
        assertNotNull(gameMcpTools.getCharacterStatus(game.getId()));
        assertNotNull(worldMcpTools.getAvailableLocations(game.getId()));
    }
}
