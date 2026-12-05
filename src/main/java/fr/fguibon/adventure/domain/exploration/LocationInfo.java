package fr.fguibon.adventure.domain.exploration;

public record LocationInfo(
        String id,
        String name,
        String description,
        boolean accessible
) {
}
