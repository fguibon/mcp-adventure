package fr.fguibon.adventure.domain.exploration;

import java.util.List;
/* LocationState tracks:
- Whether the location was visited.
- Triggered events.
- Spawned enemies.
 */
public class LocationState {
    private final String locationId;
    private boolean accessible;
    private boolean visited;
    private boolean discovered;
    private List<Event> triggeredEvents;
    private List<EnemyDefinition> spawnedEnemies;

    public LocationState(String locationId, boolean accessible, boolean visited, boolean discovered) {
        this.locationId = locationId;
        this.accessible = accessible;
        this.visited = visited;
        this.discovered = discovered;
        this.triggeredEvents = List.of();
        this.spawnedEnemies = List.of();
    }

    public String getLocationId() {
        return locationId;
    }

    public boolean isAccessible() {
        return accessible;
    }

    public void setAccessible(boolean accessible) {
        this.accessible = accessible;
    }

    public boolean isVisited() {
        return visited;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }

    public boolean isDiscovered() {
        return discovered;
    }

    public void setDiscovered(boolean discovered) {
        this.discovered = discovered;
    }

    public List<Event> getTriggeredEvents() {
        return triggeredEvents;
    }

    public void setTriggeredEvents(List<Event> triggeredEvents) {
        this.triggeredEvents = triggeredEvents;
    }

    public List<EnemyDefinition> getSpawnedEnemies() {
        return spawnedEnemies;
    }

    public void setSpawnedEnemies(List<EnemyDefinition> spawnedEnemies) {
        this.spawnedEnemies = spawnedEnemies;
    }

    @Override
    public String toString() {
        return "LocationState{" +
                "locationId='" + locationId + '\'' +
                ", visited=" + visited +
                ", discovered=" + discovered +
                ", triggeredEvents=" + triggeredEvents +
                ", spawnedEnemies=" + spawnedEnemies +
                '}';
    }
}
