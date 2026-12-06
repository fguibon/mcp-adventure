package fr.fguibon.adventure.domain.exploration;

public abstract class Entity {
    protected String id;
    protected String name;
    protected int level;
    protected int health;
    protected int maxHealth;

    public Entity(String id, String name, int level, int health, int maxHealth) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.health = health;
        this.maxHealth = maxHealth;
    }

    public void takeDamage(int amount) {
        int damageTaken = 1;
        health -= damageTaken;
        System.out.println(name + " took " + damageTaken + " damage !");
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    
}
