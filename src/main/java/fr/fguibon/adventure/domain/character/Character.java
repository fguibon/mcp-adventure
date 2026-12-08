package fr.fguibon.adventure.domain.character;

import fr.fguibon.adventure.domain.exploration.Entity;

import java.util.Objects;

public class Character extends Entity {
    private int experience;
    private String weapon;

    public Character(String id, String name, int level, int health, int maxHealth, String weapon) {
        super(id, name, level, maxHealth);
        this.experience = 0;
        this.weapon = weapon;
    }

    public int getExperience() {
        return experience;
    }

    public String getWeapon() {
        return weapon;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Character character = (Character) o;
        return experience == character.experience && Objects.equals(weapon, character.weapon);
    }

    @Override
    public int hashCode() {
        return Objects.hash(experience, weapon);
    }
}