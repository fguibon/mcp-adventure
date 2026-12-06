package fr.fguibon.adventure.application.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import fr.fguibon.adventure.domain.character.Character;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.game.GameSessionRepository;
import fr.fguibon.adventure.domain.game.SessionStatus;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.NoSuchElementException;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class GameServiceTest {

    @Mock
    private GameSessionRepository gameSessionRepository;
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
                currentLocation,
                "Wooden Sword"
        ), currentLocation);
    }

    @Test
    void shouldReturnInitialPlayerStatus() {
        when(gameSessionRepository.findById(gameSession.getId())).thenReturn(Optional.of(gameSession));
        Character player = gameService.getCharacterStatus(gameSession.getId());

        assertEquals("Arthur", player.getName());
        assertEquals(100, player.getHealth());
        assertEquals(100, player.getMaxHealth());
        assertEquals("village", player.getCurrentLocation());
        assertEquals("Wooden Sword", player.getWeapon());
    }

    @Test
    void shouldStartNewGameAndPersistIt() {
        when(gameSessionRepository.save(any(GameSession.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        GameSession started = gameService.startNewGame();

        assertNotNull(started);
        assertEquals(SessionStatus.ACTIVE, started.getStatus());
        assertEquals("village", started.getCurrentLocationId());
        assertEquals("Arthur", started.getCharacter().getName());
        verify(gameSessionRepository).save(any(GameSession.class));
    }

    @Test
    void shouldReturnGameStatus() {
        when(gameSessionRepository.findById(gameSession.getId())).thenReturn(Optional.of(gameSession));

        GameSession status = gameService.getGameStatus(gameSession.getId());

        assertSame(gameSession, status);
    }

    @Test
    void shouldThrowWhenSessionIsUnknown() {
        when(gameSessionRepository.findById(any()))
                .thenReturn(Optional.empty());

        assertThrows(
                NoSuchElementException.class,
                () -> gameService.getGameStatus(gameSession.getId())
        );
    }

    @Test
    void shouldCreateDefaultCharacter() {
        Character player = gameService.newCharacter();

        assertEquals("Arthur", player.getName());
        assertEquals(100, player.getHealth());
        assertEquals(100, player.getMaxHealth());
        assertEquals("village", player.getCurrentLocation());
        assertEquals("Wooden Sword", player.getWeapon());
    }
}
