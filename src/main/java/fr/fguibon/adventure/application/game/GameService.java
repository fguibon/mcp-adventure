package fr.fguibon.adventure.application.game;

import java.util.UUID;

import org.springframework.stereotype.Service;

import fr.fguibon.adventure.domain.character.Character;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.game.GameSessionRepository;

/* Responsible for game session lifecycle. */
@Service
public class GameService {
    private final String currentLocation = "village";

    private final GameSessionRepository gameSessionRepository;

    public GameService(GameSessionRepository gameSessionRepository) {
        this.gameSessionRepository = gameSessionRepository;
    }

    public synchronized GameSession startNewGame() {
        GameSession gameSession = new GameSession(newCharacter(), currentLocation);
        return gameSessionRepository.save(gameSession);
    }

    public synchronized GameSession getGameStatus(UUID sessionId) {
        return gameSessionRepository.findById(sessionId).orElseThrow();
    }

    public synchronized Character getCharacterStatus(UUID sessionId) {
        return getGameStatus(sessionId).getCharacter();
    }


    public synchronized Character newCharacter() {

        int health = 100;
        String playerName = "Arthur";
        return new Character(
                "player",
                playerName,
                1,
                health,
                100,
                currentLocation,
                "Wooden Sword"
        );
    }
}