package fr.fguibon.adventure.domain.character;

public record PlayerStatus(
        String name,
        int health,
        int maxHealth,
        String currentLocation,
        String weapon
) {
}