package fr.fguibon.adventure.application.game;

import java.util.Optional;
import java.util.UUID;

import fr.fguibon.adventure.domain.exploration.LocationState;
import org.springframework.stereotype.Service;

import fr.fguibon.adventure.domain.character.Character;
import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.game.GameSessionAdapter;

/* Responsible for game session lifecycle. */
@Service
public class GameService {
    private final String initialLocation = "village";

    private final GameSessionAdapter gameSessionAdapter;

    public GameService(GameSessionAdapter gameSessionAdapter) {
        this.gameSessionAdapter = gameSessionAdapter;
    }

    public synchronized GameSession startNewGame(String characterName) {
        GameSession gameSession = new GameSession(newCharacter(characterName), initialLocation);
        gameSessionAdapter.save(gameSession);
        return getGameStatus(gameSession.getId());
    }

    public synchronized GameSession getGameStatus(UUID sessionId) {
        return gameSessionAdapter.findById(sessionId).orElseThrow();
    }

    public synchronized Character getCharacterStatus(UUID sessionId) {
        return getGameStatus(sessionId).getCharacter();
    }


    public synchronized LocationState getLocationStatus(UUID sessionId) {
        return gameSessionAdapter.findById(sessionId).map(gs -> gs.getLocationStates().getLast()).orElseThrow();
    }

    public synchronized void setLocation(UUID sessionId, String locationId) {
        Optional<GameSession> gameSession = gameSessionAdapter.findById(sessionId);
        gameSession.ifPresent(session -> {
            session.setCurrentLocationId(locationId);
            session.setVisitedLocations(1); //TODO
        });
    }

    synchronized Character newCharacter(String characterName) {

        int health = 100;
        return new Character(
                "player",
                characterName,
                1,
                health,
                100,
                "Wooden Sword"
        );
    }
}