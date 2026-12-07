
package fr.fguibon.adventure;

import fr.fguibon.adventure.adapters.McpResponseDto;
import fr.fguibon.adventure.adapters.resources.WorldMcpResources;
import fr.fguibon.adventure.adapters.tools.ExplorationMcpTools;
import fr.fguibon.adventure.application.exploration.MoveResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.fguibon.adventure.adapters.tools.GameMcpTools;
import fr.fguibon.adventure.adapters.tools.WorldMcpTools;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.game.GameSessionAdapter;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class MpcAdventureApplicationTest {
    //Tools
    @Autowired
    private GameMcpTools gameMcpTools;

    @Autowired 
    private WorldMcpTools worldMcpTools;

    @Autowired
    private ExplorationMcpTools explorationMcpTools;
    // Resources
    @Autowired
    private WorldMcpResources worldMcpResources;
    //Infra
    @Autowired
    private GameSessionAdapter gameSessionAdapter;

    @Test
    void shouldStartApplicationAndRegisterGameTools() {
        assertNotNull(gameMcpTools);
        McpResponseDto mcpResponseDto = gameMcpTools.startNewGame("Lara");
        GameSession game = (GameSession) mcpResponseDto.data();
        assertNotNull(mcpResponseDto);
        assertEquals(
                explorationMcpTools.movePlayer(game.getId(), "forest").data(),
                new MoveResult("village", "forest", "You have arrived at Wolf Forest",
                        List.of(), List.of()
                ));
        assertNotNull(gameMcpTools.getCharacterStatus(game.getId()));
        assertNotNull(worldMcpTools.getAvailableLocations(game.getId()));
    }
}
