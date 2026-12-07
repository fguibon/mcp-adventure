package fr.fguibon.adventure.adapters;

public record McpResponseDto(boolean success, Object data, ErrorDto error) {
}
