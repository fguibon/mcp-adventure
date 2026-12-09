package fr.fguibon.adventure.domain.game;

import fr.fguibon.adventure.domain.exploration.LocationState;
import fr.fguibon.adventure.domain.game.GameService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import fr.fguibon.adventure.domain.character.Character;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.game.GameSessionAdapter;
import fr.fguibon.adventure.domain.game.SessionStatus;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class GameServiceTest {

    @Mock
    private GameSessionAdapter gameSessionAdapter;
    @InjectMocks
    private GameService gameService;
    private GameSession gameSession;

    @BeforeEach
    void setUp() {
        String currentLocation = "village";
        gameSession = new GameSession(new Character(
                "player",
                "Arthur",
                1,
                100,
                100,
                "Wooden Sword"
        ), currentLocation);
    }

    @Test
    void shouldReturnInitialPlayerStatus() {
        when(gameSessionAdapter.findById(gameSession.getId())).thenReturn(Optional.of(gameSession));
        Character player = gameService.getCharacterStatus(gameSession.getId());

        assertEquals("Arthur", player.getName());
        assertEquals(100, player.getHealth());
        assertEquals(100, player.getMaxHealth());
        assertEquals("Wooden Sword", player.getWeapon());
    }

    @Test
    void shouldStartNewGameAndPersistIt() {
        when(gameSessionAdapter.findById(any(UUID.class))).thenReturn(Optional.of(gameSession));
        GameSession started = gameService.startNewGame("Arthur");

        assertNotNull(started);
        assertEquals(SessionStatus.ACTIVE, started.getStatus());
        assertEquals("village", started.getCurrentLocationId());
        assertEquals("Arthur", started.getCharacter().getName());
        verify(gameSessionAdapter).save(any(GameSession.class));
    }

    @Test
    void shouldReturnGameStatus() {
        when(gameSessionAdapter.findById(gameSession.getId())).thenReturn(Optional.of(gameSession));

        GameSession status = gameService.getGameStatus(gameSession.getId());

        assertSame(gameSession, status);
    }

    @Test
    void shouldThrowWhenSessionIsUnknown() {
        when(gameSessionAdapter.findById(any()))
                .thenReturn(Optional.empty());

        assertThrows(
                NoSuchElementException.class,
                () -> gameService.getGameStatus(gameSession.getId())
        );
    }

    @Test
    void shouldCreateDefaultCharacter() {
        Character player = gameService.newCharacter("Arthur");

        assertEquals("Arthur", player.getName());
        assertEquals(100, player.getHealth());
        assertEquals(100, player.getMaxHealth());
        assertEquals("Wooden Sword", player.getWeapon());
    }

    @Test
    void shouldReturnCurrentLocation() {
        when(gameSessionAdapter.findById(gameSession.getId())).thenReturn(Optional.of(gameSession));
        LocationState current = gameService.getLocationStatus(gameSession.getId());

        assertEquals("village", current.getLocationId());
        assertThat(current.getSpawnedEnemies()).isEmpty();
    }
}
