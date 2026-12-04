package fr.fguibon.adventure.game;

public record PlayerStatus(
        String name,
        int health,
        int maxHealth,
        String currentLocation,
        String weapon
) {
}