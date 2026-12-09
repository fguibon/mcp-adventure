package fr.fguibon.adventure.domain.exploration.dto;

public record ExplorationNpcDto(String id, String name, String description, String locationId, String message) {
    public ExplorationNpcDto(String id, String name) {
        this(id, name, null, null, null);
    }
}
