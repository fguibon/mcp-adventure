# MCP Interface

## Tools

The tools update the state of the game

Category    Tool    Description
Game    start_new_game    Start a game
Game    get_game_status    Check game status
Game    save_game    Save
Exploration    get_current_location    Check your location
Exploration    get_available_locations    View available locations
Exploration    move_player    Move to another area
Exploration    inspect_location    Examine a location
Exploration    interact_with_npc    Talk to an NPC

Character    get_party_status    View your party
Character    get_character_details    View a character
Combat    get_battle_status    View battle status
Combat    perform_attack    Attack
Combat    cast_skill    Cast a skill
Combat    defend    Defend
Combat    use_item_in_battle    Use an item
Combat    flee_battle    Attempt to flee

Inventory    get_inventory    View inventory
Inventory    equip_item    Equip an item
Inventory    unequip_item    Unequip an item
Progression    get_character_progression    View character progression
Quest    get_quests    View quests
Quest    get_quest_details    View quest details
NPC  list_nearby_npcs    NPCs in the area
NPC get_npc_details    Information available about an NPC
NPC talk_to_npc    Natural language conversation
NPC get_conversation_history	History
NPC get_npc_relationship	Player relationship
Memory get_known_rumors	Accessible rumors
Memory get_world_news	World news
Memory get_npc_knowledge	Informations about an NPC
Shop inspect_shop	Inspect a shop
Shop get_shop_catalog See available articles
Shop get_item_info	Inspect a specific item
Shop buy_item	Buy
Shop sell_item	Sell
Shop get_shop_history	Transaction History
Economy get_market_conditions	Region economy status
Economy get_item_market_value	Item reference value

## Resources

These resources will allow data to be displayed without requiring any action:
URI    Content
game://status    General game status
game://world/map	Logical map of the world
game://world/locations    Discovered areas
game://party    Party members
game://inventory    Inventory
game://quests    Active quests
game://battle    Current battle
game://codex/monsters    Known monsters
game://codex/items    Discovered items

## Example of MCP Interaction

The player types in Continue:
I want to explore the forest.

The client calls get_available_locations, and then the player selects the forest.

The client then calls:
{
  "tool": "move_player",
  "arguments": {
    "locationId": "enchanted_forest"
  }
}

The server:
1. Checks whether the movement is allowed.
2. Checks the access conditions.
3. Updates the player's position.
4. Triggers an event, if applicable.
5. Returns a description and the available actions.
The response could be:

{
  “success”: true,
  “location”: {
    “id”: “enchanted_forest”,
    “name”: “Forest of Mists”,
    “description”: “An ancient forest shrouded in mist.”
  },
  “availableActions”: [
    “inspect”,
    “explore”,
    “return”
  ],
  “event”: {
    “type”: “ENCOUNTER”,
    “message”: “A goblin jumps out of the bushes.”
  }
}

The server must not allow the model to determine the result of this operation.
