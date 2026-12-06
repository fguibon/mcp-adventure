package fr.fguibon.adventure.application.exploration;

import fr.fguibon.adventure.domain.exploration.EnemyDefinition;
import fr.fguibon.adventure.domain.exploration.Event;

import java.util.List;
import java.util.Objects;

public final class MoveResult {
    private final String previousLocationId;
    private String currentLocationId;
    private String reason;
    private List<EnemyDefinition> spawnedEnemies;
    private List<Event> events;

    public MoveResult(String previousLocationId) {
        this.previousLocationId = previousLocationId;
        this.currentLocationId = previousLocationId;
        this.reason = "";
        this.spawnedEnemies = List.of();
        this.events = List.of();
    }

    public MoveResult(String previousLocationId, String currentLocationId, String reason, List<EnemyDefinition> spawnedEnemies, List<Event> events) {
        this.previousLocationId = previousLocationId;
        this.currentLocationId = currentLocationId;
        this.reason = reason;
        this.spawnedEnemies = spawnedEnemies;
        this.events = events;
    }

    public String getCurrentLocationId() {
        return currentLocationId;
    }

    public void setCurrentLocationId(String currentLocationId) {
        this.currentLocationId = currentLocationId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public List<EnemyDefinition> getSpawnedEnemies() {
        return spawnedEnemies;
    }

    public void setSpawnedEnemies(List<EnemyDefinition> spawnedEnemies) {
        this.spawnedEnemies = spawnedEnemies;
    }

    public List<Event> getEvents() {
        return events;
    }

    public void setEvents(List<Event> events) {
        this.events = events;
    }

    public boolean isSuccess() {
        return !previousLocationId.equals(currentLocationId);
    }

    public void stayInLocation(String reason) {
        this.currentLocationId = previousLocationId;
        this.reason = reason;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MoveResult that = (MoveResult) o;
        return Objects.equals(previousLocationId, that.previousLocationId) && Objects.equals(currentLocationId, that.currentLocationId) && Objects.equals(spawnedEnemies, that.spawnedEnemies) && Objects.equals(events, that.events);
    }

    @Override
    public int hashCode() {
        return Objects.hash(previousLocationId, currentLocationId, spawnedEnemies, events);
    }

    @Override
    public String toString() {
        return "MoveResult{" +
                "previousLocationId='" + previousLocationId + '\'' +
                ", currentLocationId='" + currentLocationId + '\'' +
                ", success='" + isSuccess() + '\'' +
                ", reason='" + reason + '\'' +
                ", spawnedEnemies=" + spawnedEnemies +
                ", events=" + events +
                '}';
    }
}
