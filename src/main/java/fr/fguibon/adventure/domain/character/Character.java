package fr.fguibon.adventure.domain.character;

import fr.fguibon.adventure.domain.exploration.Entity;

public class Character extends Entity {
    private int experience;
    private String currentLocation;
    private String weapon;

    public Character(String id, String name, int level, int health, int maxHealth, String currentLocation, String weapon) {
        super(id, name, level, health, maxHealth);
        this.experience = 0;
        this.currentLocation = currentLocation;
        this.weapon = weapon;
    }

    public int getExperience() {
        return experience;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public String getWeapon() {
        return weapon;
    }

    public void gainExperience(int amount) {
        experience += amount;
        if (experience >= 100) {
            levelUp();
        }
    }

    private void levelUp() {
        level++;
        experience -= 100;
        health += 20;
        System.out.println(name + " leveled up to " + level + " !");
    }
}