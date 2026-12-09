package fr.fguibon.adventure.domain.world;

import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.domain.world.dto.*;

public class WorldMapper {

    static WorldDto toWorldDto(WorldDefinition worldDefinition) {
        return new WorldDto(
                worldDefinition.locations().stream().map(WorldMapper::toLocationDto).toList()
        );
    }

    static WorldLocationDto toLocationDto(LocationDefinition locationDefinition) {
        return new WorldLocationDto(
                locationDefinition.id(),
                locationDefinition.name(),
                locationDefinition.description(),
                locationDefinition.hostile(),
                locationDefinition.npcs().stream().map(n -> toReferenceDto(n.id(), n.name())).toList(),
                locationDefinition.exits().stream().map(ex -> toReferenceDto(ex.id(), ex.name())).toList(),
                locationDefinition.enemies().stream().map(ex -> toReferenceDto(ex.id(), ex.name())).toList()
        );
    }

    static WorldNpcDto toNpcDto(NpcDefinition npcDefinition) {
        return new WorldNpcDto(npcDefinition.getId(), npcDefinition.getName(), npcDefinition.description(), npcDefinition.locationId());
    }

    static WorldReferenceDto toReferenceDto(String id, String name) {
        return new WorldReferenceDto(id, name);
    }
}
