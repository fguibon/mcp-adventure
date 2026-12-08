package fr.fguibon.adventure.domain.exploration;

/* Defines an enemy template */
public class EnemyDefinition extends Entity {
    private final String type;

    public EnemyDefinition(String id, String name, int level, int health, int maxHealth, String type) {
        super(id, name, level, maxHealth);
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
