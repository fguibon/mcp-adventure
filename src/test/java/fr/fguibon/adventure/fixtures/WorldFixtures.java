package fr.fguibon.adventure.fixtures;

import fr.fguibon.adventure.domain.npc.NpcDefinition;
import fr.fguibon.adventure.domain.npc.NpcShortDefinition;
import fr.fguibon.adventure.domain.world.ExitDefinition;
import fr.fguibon.adventure.domain.world.LocationDefinition;
import fr.fguibon.adventure.domain.world.WorldDefinition;
import java.util.List;

public final class WorldFixtures {

  public static final NpcDefinition NPC_DEFINITION =
      new NpcDefinition("merchant", "Alfred", 50, 500, "He sells basic potions", "village");
  public static final ExitDefinition EXIT_DEFINITION =
      new ExitDefinition("forest", "Path to the forest");

  public static final LocationDefinition VILLAGE_DEFINITION =
      new LocationDefinition(
          "village",
          "Starter Village",
          "Small village surrounded by mountains.",
          true,
          false,
          List.of(new NpcShortDefinition(NPC_DEFINITION.getId(), NPC_DEFINITION.getName())),
          List.of(EXIT_DEFINITION),
          List.of());
  public static final LocationDefinition FOREST_DEFINITION =
      new LocationDefinition(
          "forest",
          "Wolf Forest",
          "Dark forest with wolfs roaming around.",
          true,
          true,
          List.of(),
          List.of(),
          List.of());
  public static final LocationDefinition CAVE_DEFINITION =
      new LocationDefinition(
          "cave",
          "Forgotten Cave",
          "Mysterious cave.",
          false,
          true,
          List.of(),
          List.of(),
          List.of());
  public static final List<LocationDefinition> locations =
      List.of(VILLAGE_DEFINITION, FOREST_DEFINITION, CAVE_DEFINITION);

  public static final WorldDefinition WORLD_DEFINITION = new WorldDefinition(locations);
}
