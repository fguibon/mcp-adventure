package fr.fguibon.adventure.game;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class GameService {

    private final String playerName = "Arthur";
    private int health = 100;
    private String currentLocation = "village";

    private final List<LocationInfo> locations = List.of(
            new LocationInfo(
                    "village",
                    "Village de départ",
                    "Un petit village paisible entouré de montagnes.",
                    true
            ),
            new LocationInfo(
                    "forest",
                    "Forêt des murmures",
                    "Une forêt sombre où rôdent des créatures.",
                    true
            ),
            new LocationInfo(
                    "cave",
                    "Grotte oubliée",
                    "Une grotte mystérieuse, encore inaccessible.",
                    false
            )
    );

    public synchronized PlayerStatus getPlayerStatus() {
        return new PlayerStatus(
                playerName,
                health,
                100,
                currentLocation,
                "Épée en bois"
        );
    }

    public synchronized List<LocationInfo> getAvailableLocations() {
        return locations.stream()
                .filter(LocationInfo::accessible)
                .toList();
    }

    public synchronized String movePlayer(String destinationId) {
        LocationInfo destination = locations.stream()
                .filter(location -> location.id().equals(destinationId))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Lieu inconnu : " + destinationId
                        )
                );

        if (!destination.accessible()) {
            return "Ce lieu n'est pas encore accessible.";
        }

        currentLocation = destination.id();

        return "Arthur se déplace vers : " + destination.name()
                + ". " + destination.description();
    }
}