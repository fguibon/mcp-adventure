# mcp-adventure
Java App with an mcp server and rpg elements engine

# Ideas
Textual RPGs
Mardek
Skyrim

# Stack
Java 25
Spring Boot and Spring AI

Continue et MCP Inspector for testing
Ollama
qwen3:4b

# Testing

## Launch MCP Server

## Ollama
ollama pull qwen3:4b
ollama run

## Vs Code
Continue plugin

name: Main Config
version: 1.0.0
schema: v1
models:
  - name: Qwen3 4B Agent
    provider: ollama
    model: qwen3:4b
    apiBase: http://localhost:11434
    roles:
      - chat
      - edit
      - apply
    capabilities:
      - tool_use

## Mcp Inspector

Run git bash then
npx @modelcontextprotocol/inspector

# Global Architecture

MCP client / LLM     <======> MCP Server <======> Game Engine
UI client            <======>  API REST  <======> Game Engine

The llm purpose here is to use the correct tools and narrate what the server is returning.