package fr.fguibon.adventure.domain.world.dto;

import java.util.List;

public record WorldLocationDefinitionDto(String id,
                                         String name,
                                         String description,
                                         boolean hostile,
                                         List<WorldReferenceDto> npcs,
                                         List<WorldReferenceDto> exits,
                                         List<WorldReferenceDto> enemies
                                         ) {
}
