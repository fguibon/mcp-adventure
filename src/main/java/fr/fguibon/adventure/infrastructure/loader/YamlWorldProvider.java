package fr.fguibon.adventure.infrastructure.loader;

import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.domain.npc.NpcShortDefinition;
import fr.fguibon.adventure.domain.world.ExitDefinition;
import fr.fguibon.adventure.domain.world.LocationDefinition;
import fr.fguibon.adventure.domain.world.WorldAdapter;
import fr.fguibon.adventure.domain.world.WorldDefinition;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class YamlWorldProvider implements WorldAdapter {
    public final NpcDefinition npcDefinition = new NpcDefinition("merchant", "Alfred", 50, 500, "He sells basic potions", "village");
    public final ExitDefinition exitDefinition = new ExitDefinition("forest", "Path to the Forest");

    private final List<LocationDefinition> locations = List.of(
            new LocationDefinition(
                    "village",
                    "Starter Village",
                    "Small village surrounded by mountains.",
                    true,
                    false,
                    List.of(new NpcShortDefinition(npcDefinition.getId(), npcDefinition.getName())), List.of(exitDefinition), List.of()),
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
    private final WorldDefinition worldDefinition;

    private final List<NpcDefinition> npcDefinitions = List.of(npcDefinition);

    public YamlWorldProvider(){
        this.worldDefinition = new WorldDefinition(locations);
    }

    @Override
    public WorldDefinition getMap(){
        return worldDefinition;
    }

    @Override
    public Optional<LocationDefinition> getLocation(String locationId) {
        return locations.stream()
                .filter(l -> l.id().equals(locationId))
                .findFirst();
    }

    @Override
    public Optional<NpcDefinition> getNpc(String npcId) {
        return npcDefinitions.stream()
                .filter(npcDefinition -> npcDefinition.getId().equals(npcId))
                .findFirst();
    }
}
