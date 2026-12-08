package fr.fguibon.adventure.domain.npc;

import fr.fguibon.adventure.domain.exploration.Entity;

import java.util.Objects;

/* Defines a static NPC */
public final class NpcDefinition extends Entity {
    private final String description;
    private final String locationId;

    public NpcDefinition(String id, String name, int level, int maxHealth, String description, String locationId) {
        super(id, name, level, maxHealth);
        this.description = description;
        this.locationId = locationId;
    }

    public String description() {
        return description;
    }

    public String locationId() {
        return locationId;
    }

    public NpcShortDefinition shortDefinition() {
        return new NpcShortDefinition(this.id, this.name);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (NpcDefinition) obj;
        return Objects.equals(this.description, that.description) &&
                Objects.equals(this.locationId, that.locationId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, locationId);
    }

    @Override
    public String toString() {
        return "NpcDefinition[" +
                "description=" + description + ", " +
                "locationId=" + locationId + ']';
    }

    public record NpcShortDefinition(String id, String name){}
}
