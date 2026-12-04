package fr.fguibon.adventure.game;

public record LocationInfo(
        String id,
        String name,
        String description,
        boolean accessible
) {
}
