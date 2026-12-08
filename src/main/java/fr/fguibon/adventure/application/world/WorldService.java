package fr.fguibon.adventure.application.world;

import java.util.List;
import java.util.UUID;

import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.domain.world.ExitDefinition;
import org.springframework.stereotype.Service;
import fr.fguibon.adventure.domain.world.LocationDefinition;
import fr.fguibon.adventure.domain.world.WorldDefinition;

/* Responsible for static world information. */
@Service
public class WorldService {
    public final NpcDefinition npcDefinition = new NpcDefinition("merchant", "Alfred", 50, 500, "He sells basic potions", "village");
    public final ExitDefinition exitDefinition = new ExitDefinition("forest", "Path to the Forest");

    private final List<LocationDefinition> locations = List.of(
            new LocationDefinition(
                    "village",
                    "Starter Village",
                    "Small village surrounded by mountains.",
                    true,
                    false,
                    List.of(npcDefinition.shortDefinition()), List.of(exitDefinition), List.of()),
            new LocationDefinition(
                    "forest",
                    "Wolf Forest",
                    "Dark forest with wolfs roaming around.",
                    true,
                    true,
                    List.of(),
                    List.of(),
                    List.of()),
            new LocationDefinition(
                    "cave",
                    "Forgotten Cave",
                    "Mysterious cave.",
                    false,
                    true,
                    List.of(),
                    List.of(),
                    List.of())
    );
    private final WorldDefinition worldDefinition = new WorldDefinition(locations);

    private final List<NpcDefinition> npcDefinitions = List.of(npcDefinition);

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
        return npcDefinitions.stream()
                .filter(npcDefinition -> npcDefinition.getId().equals(npcId))
                .findFirst()
                .orElseThrow();
    }

}
