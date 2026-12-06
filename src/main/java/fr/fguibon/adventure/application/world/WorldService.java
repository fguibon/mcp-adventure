package fr.fguibon.adventure.application.world;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.domain.world.LocationDefinition;
import fr.fguibon.adventure.domain.world.WorldDefinition;

/* Responsible for static world information. */
@Service
public class WorldService {
    private final WorldDefinition worldDefinition = new WorldDefinition();    

    private final List<LocationDefinition> locations = List.of(
            new LocationDefinition(
                    "village",
                    "Starter Village",
                    "Small village surrounded by mountains.",
                    true,
                    false
            ),
            new LocationDefinition(
                    "forest",
                    "Wolf Forest",
                    "Dark forest with wolfs roaming around.",
                    true,
                    true
            ),
            new LocationDefinition(
                    "cave",
                    "Forgotten Cave",
                    "Mysterious cave.",
                    false,
                    true
            )
    );

    

    public WorldService() {}

    public synchronized WorldDefinition getWorldMap() {
        return worldDefinition;
    }

    public synchronized LocationDefinition getLocationInformation(String locationId) {
        return locations.stream()
        .filter(l -> l.id().equals(locationId))
        .findFirst()
        .orElseThrow();
    }

    public synchronized List<LocationDefinition> getAvailableLocations(UUID sessionId) {
        return locations.stream()
                .filter(LocationDefinition::accessible)
                .toList();
    }

    public synchronized NpcDefinition getNpcDefinition(String npcId) {
        return new NpcDefinition("merchant", "Alfred", "He sells basic potions", "village");
    }

}
