package fr.fguibon.adventure.application.mcp;

public record McpResponseDto(boolean success, Object data, ErrorDto error) {
}
