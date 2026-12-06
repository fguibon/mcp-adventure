package fr.fguibon.adventure.domain.game;

import java.util.Optional;
import java.util.UUID;

public interface GameSessionAdapter {
    Optional<GameSession> findById(UUID sessionId);

    void save(GameSession session);

    boolean existsById(UUID sessionId);
}
