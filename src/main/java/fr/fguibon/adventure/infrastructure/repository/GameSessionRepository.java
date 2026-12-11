package fr.fguibon.adventure.infrastructure.repository;

import fr.fguibon.adventure.domain.game.GameSession;
import fr.fguibon.adventure.domain.game.GameSessionAdapter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class GameSessionRepository implements GameSessionAdapter {
  private final Map<UUID, GameSession> sessions;

  public GameSessionRepository() {
    this.sessions = new HashMap<>();
  }

  @Override
  public void save(GameSession gameSession) {
    this.sessions.putIfAbsent(gameSession.getId(), gameSession);
  }

  @Override
  public Optional<GameSession> findById(UUID sessionId) {
    return Optional.ofNullable(this.sessions.get(sessionId));
  }

  @Override
  public boolean existsById(UUID sessionId) {
    return sessions.containsKey(sessionId);
  }
}
