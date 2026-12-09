package fr.fguibon.adventure.domain.exploration.dto;

import fr.fguibon.adventure.domain.exploration.EnemyDefinition;
import fr.fguibon.adventure.domain.exploration.Event;

import java.util.List;

public record ExplorationLocationDto(
        String id,
        String name,
        String description,
        boolean hostile,
        boolean accessible,
        boolean visited,
        boolean discovered,
        List<Event> triggeredEvents,
        List<EnemyDefinition> spawnedEnemies
) {
}
