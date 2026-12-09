package fr.fguibon.adventure.domain.world;

import fr.fguibon.adventure.domain.exploration.EnemyShortDefinition;
import fr.fguibon.adventure.domain.npc.NpcShortDefinition;

import java.util.List;

/* Defines a location and its contents */
public record LocationDefinition(
        String id,
        String name,
        String description,
        boolean accessible,
        boolean hostile,
        List<NpcShortDefinition> npcs,
        List<ExitDefinition> exits,
        List<EnemyShortDefinition> enemies) {
}
