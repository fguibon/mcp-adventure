package fr.fguibon.adventure.domain.world;

import fr.fguibon.adventure.domain.npc.NpcShortDefinition;
import fr.fguibon.adventure.domain.world.dto.*;
import org.jspecify.annotations.NonNull;

public class WorldDefinitionMapper {

    static WorldDefinitionDto toDto(WorldDefinition worldDefinition) {
        return new WorldDefinitionDto(
                worldDefinition.locations().stream().map(WorldDefinitionMapper::toDto).toList()
        );
    }

    static WorldLocationDefinitionDto toDto(LocationDefinition locationDefinition) {
        return new WorldLocationDefinitionDto(
                locationDefinition.id(),
                locationDefinition.name(),
                locationDefinition.description(),
                locationDefinition.hostile(),
                locationDefinition.npcs().stream().map(n -> toReferenceDto(n.id(), n.name())).toList(),
                locationDefinition.exits().stream().map(ex -> toReferenceDto(ex.id(), ex.name())).toList(),
                locationDefinition.enemies().stream().map(ex -> toReferenceDto(ex.id(), ex.name())).toList()
        );
    }

    static WorldReferenceDto toReferenceDto(String id, String name) {
        return new WorldReferenceDto(id, name);
    }
}
