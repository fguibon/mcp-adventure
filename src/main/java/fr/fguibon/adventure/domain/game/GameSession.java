package fr.fguibon.adventure.domain.game;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import fr.fguibon.adventure.domain.character.Character;
import fr.fguibon.adventure.domain.exploration.LocationState;

public class GameSession{
    private UUID id;
    private SessionStatus status;
    private Character character;
    private String currentLocationId;
    private List<LocationState> locationStates;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private int visitedLocations;

    public GameSession(Character character, String currentLocationId) {
        this.id = UUID.randomUUID();
        this.status = SessionStatus.ACTIVE;
        this.character = character;
        this.currentLocationId = currentLocationId;
        this.locationStates = List.of(new LocationState(currentLocationId, true, true, true));
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.visitedLocations = 0;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public SessionStatus getStatus() {
        return status;
    }
    public void setStatus(SessionStatus status) {
        this.status = status;
    }
    public Character getCharacter() {
        return character;
    }
    public void setCharacter(Character character) {
        this.character = character;
    }
    public String getCurrentLocationId() {
        return currentLocationId;
    }
    public List<LocationState> getLocationStates() {
        return locationStates;
    }
    public void setLocationStates(List<LocationState> locationStates) {
        this.locationStates = locationStates;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getVisitedLocations() {
        return visitedLocations;
    }

    public void addVisitedLocations(String locationId) {
        boolean notVisitedYet = this.getLocationStates().stream().noneMatch(ls -> ls.getLocationId().equals(locationId));
        this.currentLocationId = locationId;
        if(notVisitedYet) this.visitedLocations++;
    }
}
