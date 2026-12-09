package fr.fguibon.adventure.domain.world;

import fr.fguibon.adventure.domain.npc.NpcDefinition;

import java.util.Optional;

public interface WorldAdapter {
    WorldDefinition getMap();

    Optional<LocationDefinition> getLocation(String locationId);

    Optional<NpcDefinition> getNpc(String npcId);
}
