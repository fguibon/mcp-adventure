# Technical Design

## 1. Stack

| Technology            | Choice               | 
| ----------            | --------             |
|Java                   | 25                   |
|Spring Boot            | 4.2.0    |
|Spring AI              | 2.1.0                |
|Build                  | Maven          |
|MCP Protocol           | Steamable HTTP |
|Persistence            | PostgreSQL               |
|MCP Client             | Continue + MCP Inspector      |
| Hosting     | OVH     |

## 2. Project Organisation
mcp-adventure/
│
├── pom.xml
│
├── src/main/java/com/adventure/
│   │
│   ├── AdventureApplication.java
│   │
│   ├── domain/
│   │   ├── character/
│   │   ├── combat/
│   │   ├── exploration/
│   │   ├── inventory/
│   │   ├── progression/
│   │   ├── quest/
│   │   ├── game/
│   │   ├── npc/
│   │   ├── dialogue/
│   │   ├── memory/
│   │   ├── shop/
│   │   ├── world/
│   ├── application/
│   │   ├── game/
│   │   ├── combat/
│   │   ├── exploration/
│   │   ├── character/
│   │   ├── npc/
│   │   ├── dialogue/
│   │   ├── memory/
│   │   ├── shop/
│   │   └── inventory/
│   │
│   ├── infrastructure/
│   │   ├── persistence/
│   │   ├── content/
│   │   ├── configuration/
│   │   └── ai/
│   │       ├── narration/
│   │       ├── dialogue/
│   │       ├── memory/
│   │       └── prompts/
│   │
│   └── adapters/
│       ├── mcp/
│       └── rest/
│
├── src/main/resources/
│   ├── application.yml
│   └── game-data/
│       ├── zones/
│       ├── monsters/
│       ├── items/
│       ├── skills/
│       ├── characters/
│       └── quests/
│
└── src/test/
    └── java/com/adventure/

### 2.1 Domain models
Model    | Responsibility
GameSession  |  Player's game session|
Player  |  Owner of the game session|
Character  |  Hero or companion|
CharacterStats  |  Characteristics|
CharacterSkill |   Known and mastered skill|
Equipment |   Weapon, armor, or accessory|
Item  |  Usable item or piece of equipment|
Inventory  |  Inventory|
Zone  |  Explorable region|
Location  |  Location within a zone|
Monster |   Definition of an enemy|
Battle  |  Ongoing battle|
Combatant  |  Participant in the battle|
Skill |   Definition of a skill|
Quest  |  Definition of a quest|
QuestProgress   | Progress of a quest|
Memory | Management of memory |

An important distinction: it is essential to separate content definitions from the instances used during a game session.

For example:
- MonsterDefinition describes a generic goblin.
- MonsterInstance represents a specific goblin in a battle.
- ItemDefinition describes a sword.
- EquipmentInstance represents the sword carried by a character.
This prevents mixing the game's static data with the dynamic state of each game session.

####  Technical model of memory
The ‘memory’ is a sub-domain that is independent of the dialogue.

The main entities would be:
Entity    Role
WorldEvent    Event occurring in the world
WorldRumour    Information likely to circulate
NPCKnowledge    Information known to an NPC
NPCMemory    Individual memories
MemoryFact    Memorised fact
MemoryPropagation    Transmission of information
ConversationSummary    Summary of a conversation

An individual memory could be represented as follows:
{
  ‘npcId’: ‘merchant_aldric’,
  ‘playerId’: ‘player_001’,
  ‘facts’: [
    {
      ‘type’: ‘PURCHASE’,
      ‘subject’: ‘iron_sword’,
      ‘description’: ‘The player bought an iron sword’,
      ‘importance’: 2
    },
    {
      ‘type’: ‘PROMISE’,
      ‘description’: ‘The player promised to find his brother’,
      ‘importance’: 5
    }
  ],
  ‘relationship’: {
    ‘affinity’: 35,
    ‘trust’: 60,
    ‘reputation’: 20
  }
}

### 2.2 Services

Service    Responsibility
GameService    Game creation and management
ExplorationService    Movement and interactions
CombatService    Combat management
TurnService    Turn order and validation
DamageCalculator    Damage calculation
CharacterService    Character management
ProgressionService    Experience and levels
SkillMasteryService    Skill Learning
InventoryService    Inventory and Equipment
QuestService    Quests and Objectives
RewardService    Reward Distribution
NpcService    NPC lifecycle
NpcRelationshipService    Affinity and trust
DialogueService    Conversation orchestration
DialogueContextBuilder    LLM context construction
NpcMemoryService    Recording memories
MemoryRetrievalService    Selecting relevant memories
WorldKnowledgeService    Information known to NPCs
RumorPropagationService    Spreading rumours
WorldEventService    Global and regional events
ShopService    Shop management
PricingService    Price calculation
SupplyDemandService    Supply and demand
ShopTransactionService    Purchases and sales

## 3. Persistence and Data Management
First in-memory then PostreSQL saves

### 3.1 Target Persistence Model
Here is an initial proposal for PostgreSQL tables:

Main Tables
game_session Games and General Status

player Players and Profiles

character Heroes and Companions

character_stats Statistics

character_skill  Skills and Proficiency

inventory  Inventories

inventory_item  Items Owned

equipment_slot  Equipped Items

battle  Ongoing Battles

battle_combatant  Participants and Battle Status

quest_progress  Quest Progress

game_event  Event History

Static definitions of areas, monsters, skills, and items will initially be stored in versioned YAML or JSON files.

This allows the game content to be modified without changing the SQL structures every time a monster or item is added.

Other tables
npc_definition    Identity and personality
npc_state    Mood, availability, status
npc_relationship    Relationships with the player
conversation    Dialogue sessions
conversation_message    Messages
npc_memory    Individual memories
npc_knowledge    Acquired knowledge
world_event    World events
world_rumour    Rumours
rumour_propagation    Spread
shop    Shops
shop_catalogue    Product catalogue
shop_inventory    Stock levels
shop_transaction    Purchases and sales
regional_market    Economic conditions
market_history    Price history

### 3.2 Backup Management
I propose the following approach:
- Each entity has a unique identifier.
- Every valid action changes its state.
- Changes are saved within a transaction.
- Each player has a version of their state.
- Actions are rejected if they no longer match the expected state.
For example, two simultaneous calls should not allow a player to perform two attacks when the engine expects only a single action.

In particular, we will use:
- @Transactional for atomic business operations.
- Optimistic locking with @Version on mutable aggregates.
- Action identifiers to prevent duplicate executions when queries are repeated.

Save of event logs to understand how a transaction evolved and to diagnose errors.

## 4. LLM Role

AI should be a storyteller and an assistant, not the game engine.

Separation of responsibilities

Game Engine – business logic
- Damage calculation
- Action validation
- Turn management
- Reward allocation
- Level calculation
- Inventory management


LLM – narrative experience
- Rewording of descriptions
- NPC dialogue
- Narration of events
- Advice to the player
- Help with understanding the mechanics

Practical example
The engine returns:
{
  ‘event’: ‘MONSTER_DEFEATED’,
  ‘monster’: ‘Goblin’,
  ‘damage’: 25,
  ‘experienceGained’: 30,
  ‘goldGained’: 12
}

The LLM turns this into a narrative:
The goblin collapses into the fallen leaves. You collect 12 gold coins and gain 30 experience points.

The LLM cannot decide to award 100 gold coins or 200 experience points.
Future use of Spring AI
Spring AI will be able to operate within a dedicated layer:
- NarrationService
- DialogueService
- NpcConversationService

The dialogue and key events are within the game’s content. The AI will be able to enhance these, but must not invent events that alter the rules or the progression.

### Personality and prompts
Each NPC will have a personality configuration.

Example:
id: merchant_aldric

identity:
  name: Aldric
  role: merchant
  age: 52

personality:
  traits:
    - grumpy
    - generous
    - suspicious

  speaking-style: informal
  humour: dry

knowledge:
  allowed-topics:
    - local-news
    - commerce
    - forest
  forbidden-information:
    - hidden-treasure-location 

Generation parameters will be configured and tested on a per-character or per-character-category basis.

However, prompts should be regarded as generation instructions, never as a safety boundary. The data provided to the model must be treated as unreliable, particularly previous dialogue and information provided by the player.

## 5. Tests

Unit tests for calculators
Application tests for use cases
Integration tests for services and repositories

Examples of business tests
Combat
- A character cannot attack twice in the same turn.
- A character who has been knocked out cannot take any action.
- An attack inflicts at least one point of damage.
- A skill cannot be cast if the character has insufficient MP.
- Once a combat has ended, no further actions can be taken.

Progression
- Experience points are awarded correctly.
- Levelling up increases stats.
- A skill can be mastered.
- A skill that has been permanently learnt remains available after changing equipment.

Exploration
- A move to an inaccessible area is not permitted.
- A valid move changes the character’s position.
- An event cannot be triggered twice if its rule specifies that it can only be triggered once.

Complete validation scenario
I consider this scenario to be an excellent end-to-end test:
1. Create a game.
2. View the character.
3. Leave the village.
4. Explore the forest.
5. Trigger a battle.
6. Defeat a goblin.
7. Gain experience and gold.
8. Level up.
9. Collect a sword.
10. Equip the sword.
11. Learn a skill.
12. Check the save file.
13. Restart the server.
14. Resume the game.

## 6. Deployment
Portable deployment through Docker
- Client MCP /REST
- Caddy (reverse proxy)
- Server Spring Boot (MCP - REST - Game Engine)
- PostgreSQL

The infrastructure deliverables will be:
- Dockerfile
- compose.yaml
- Caddyfile
- Spring configuration per environment.
- PostgreSQL initialisation scripts.
- Flyway migration scripts.
- Database backups.
- Health checks and logs.