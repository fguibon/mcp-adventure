package fr.fguibon.adventure.domain.game;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class GameSessionRepository {
    private Map<UUID, GameSession> sessions;

    public GameSessionRepository(){
        this.sessions = new HashMap<>();
    }

    public GameSession save(GameSession gameSession) {
        this.sessions.putIfAbsent(gameSession.getId(), gameSession);
        return gameSession;
    }

    public Optional<GameSession> findById(UUID sessionId) {
        return Optional.ofNullable(this.sessions.get(sessionId));
    }

    public boolean existsById(UUID sessionId) {
        return sessions.containsKey(sessionId);
    }
}
