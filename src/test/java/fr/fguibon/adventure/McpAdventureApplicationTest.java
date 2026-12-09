
package fr.fguibon.adventure;

import fr.fguibon.adventure.application.mcp.McpResponseDto;
import fr.fguibon.adventure.application.mcp.resources.GameMcpResources;
import fr.fguibon.adventure.application.mcp.resources.WorldMcpResources;
import fr.fguibon.adventure.application.mcp.tools.ExplorationMcpTools;
import fr.fguibon.adventure.domain.exploration.MoveResult;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.fguibon.adventure.application.mcp.tools.GameMcpTools;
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
    private ExplorationMcpTools explorationMcpTools;
    // Resources
    @Autowired
    private WorldMcpResources worldMcpResources;
    @Autowired
    private GameMcpResources gameMcpResources;
    //Infra
    @Autowired
    private GameSessionAdapter gameSessionAdapter;

    @Test
    void shouldStartApplicationAndRegisterGameTools() throws LocationUnknownException {
        assertNotNull(gameMcpTools);
        McpResponseDto mcpResponseDto = gameMcpTools.startNewGame("Lara");
        GameSession game = (GameSession) mcpResponseDto.data();
        assertNotNull(mcpResponseDto);
        assertEquals(
                explorationMcpTools.movePlayer(game.getId(), "forest").data(),
                new MoveResult("forest",
                        List.of(), List.of()
                ));
        assertNotNull(gameMcpResources.getCharacterStatus(game.getId().toString()));
        assertNotNull(worldMcpResources.getLocationDetails(game.getCurrentLocationId()));
    }
}
