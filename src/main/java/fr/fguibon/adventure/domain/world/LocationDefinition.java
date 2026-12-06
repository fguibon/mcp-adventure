package fr.fguibon.adventure.domain.world;

/* Defines a location and its contents */
public record LocationDefinition(
        String id,
        String name,
        String description,
        boolean accessible,
        boolean hostile
) {
}
