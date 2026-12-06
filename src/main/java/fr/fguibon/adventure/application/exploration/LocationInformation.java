package fr.fguibon.adventure.application.exploration;

import fr.fguibon.adventure.domain.exploration.EnemyDefinition;
import fr.fguibon.adventure.domain.exploration.Event;

import java.util.List;

public record LocationInformation(
        String id,
        String name,
        String description,
        boolean accessible,
        boolean hostile,
        boolean visited,
        boolean discovered,
        List<Event> triggeredEvents,
        List<EnemyDefinition> spawnedEnemies
) {
}
