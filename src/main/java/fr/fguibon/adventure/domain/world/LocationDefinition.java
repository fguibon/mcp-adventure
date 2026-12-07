package fr.fguibon.adventure.domain.world;

import fr.fguibon.adventure.domain.exploration.EnemyDefinition;
import fr.fguibon.adventure.domain.npc.NpcDefinition;

import java.util.List;

/* Defines a location and its contents */
public record LocationDefinition(
        String id,
        String name,
        String description,
        boolean accessible,
        boolean hostile,
        List<NpcDefinition> npcs,
        List<ExitDefinition> exits,
        List<EnemyDefinition> enemies) {
}
