package fr.fguibon.adventure.domain.game;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.fguibon.adventure.domain.character.PlayerStatus;
import fr.fguibon.adventure.domain.exploration.LocationInfo;

@Service
public class GameService {

    private final String playerName = "Arthur";
    private int health = 100;
    private String currentLocation = "village";

    private final List<LocationInfo> locations = List.of(
            new LocationInfo(
                    "village",
                    "Starter Village",
                    "Small village surrounded by mountains.",
                    true
            ),
            new LocationInfo(
                    "forest",
                    "Wolf Forest",
                    "Dark forest with wolfs roaming around.",
                    true
            ),
            new LocationInfo(
                    "cave",
                    "Forgotten Cave",
                    "Mysterious cave.",
                    false
            )
    );

    public synchronized PlayerStatus getPlayerStatus() {
        return new PlayerStatus(
                playerName,
                health,
                100,
                currentLocation,
                "Wooden Sword"
        );
    }

    public synchronized List<LocationInfo> getAvailableLocations() {
        return locations.stream()
                .filter(LocationInfo::accessible)
                .toList();
    }

    public synchronized String movePlayer(String locationId) {
        LocationInfo location = locations.stream()
                .filter(loc -> loc.id().equals(locationId))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unknown location : " + locationId
                        )
                );

        if (!location.accessible()) {
            return "This location is not accessible yet.";
        }

        currentLocation = location.id();

        return "Arthur moves to : " + location.name()
                + ". " + location.description();
    }
}