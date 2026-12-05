# Game Design

## Game Loop
Explore -> Event -> Rewards -> Progression -> back to exploration with more unlocked things

## Principles
| Name                  | Implementation                        | 
| ----------            | --------                              |
|Exploration            | World with interconnected zones       |
|Characters             | Companions with the player at core    |
|Combat system          | Turn based encounters                 |
|Hybrid progression     | levels, equipement, mastery           |
|Inventory              | Objects, weapons, armors, accessories |
|Lore                   | Dialogs, events, quests               |
|Experience             | Textual RPG first then 2D client      |

## Exploration
Each zone has:
- A unique identifier.
- A name and a description.
- Exits to other zones.
- NPCs.
- Events.
- Possible encounters.
- Items and resources.
- Any access requirements.

The engine must be able to respond to actions such as:
- Where am I?
- What's around me?
- What can I examine?
- Where can I go?
- Who can I meet?

Business rules
1. A player can only move through accessible exits.
2. Movement updates the current location.
3. Entering a location marks it as visited.
4. Entering a hostile location spawns all configured enemies.
5. Enemies are spawned only once per session.
6. NPCs are static and cannot move.
7. Invalid destinations cannot change game state.
8. Static world definitions cannot be modified by gameplay.

## Characters (heroes)
Each character has the following attributes:
Attribute    Usage
HP    Health Points
MP    Magic Points
STR    Physical Strength
DEF    Physical Defense
INT    Magic Power
RES    Magic Resistance
AGI    Agility and Initiative
LUK    Luck and Special Effects

I recommend distinguishing between:
- The character: identity, backstory, class, and progression.
- The character's attributes: base stats and derived stats.
- The character's equipment: items currently equipped.
- The character's skills: known and mastered skills.
- The character's status: alive, knocked out, poisoned, etc.
The player will be able to recruit companions to join their team.

## Combat system
Combat proceeds in successive turns.

Each fighter has an initiative value based on their agility. At the start of combat, the order of actions is determined.

Available actions:
Action    Description
Attack    Standard physical attack
Magic    Uses MP to cast a spell
Defense    Reduces damage from the opponent’s next turn
Item    Uses a potion or an item
Flee    Attempts to leave the battle

Rules:
- Max 4 heroes including the player in a party
- Combatants act in order of initiative.
- An attack targets a living opponent.
- A skill consumes MP if necessary.
- Defense reduces damage taken until the combatant’s next turn.
- A character with 0 HP is KO’d.
- Combat ends when all enemies or all allies are knocked out, or when the player successfully flees.
- Rewards are distributed only at the end of combat.

Example of an initial damage formula:
\[
Damage = max(1, ATK + Bonus - DEF)
\]

The engine will then apply elemental multipliers, critical hits, and resistances.

Example of a battle:
Battle – Forest of Mists - In progress
Aldric – Warrior HP 85/100 · MP 20/30
Goblin HP 30/50

Battle Log
- Aldric attacks the Goblin: 20 damage.
- The Goblin counterattacks: 15 damage.
- It’s Aldric’s turn.

What would you like to do?
- Attack
- Use a skill
- Defend
- Use an item
- Flee

## Progression system
A. Level-Based Progression
- Gain experience.
- Unlock attribute points.
- Increase HP and MP.
- Unlock certain equipment slots or skills depending on the class.
B. Equipment-Based Progression
- Weapons increase damage.
- Armor increases defense.
- Accessories provide specific bonuses.
- Certain pieces of equipment grant access to skills.
C. Progression Through Mastery

Each skill has its own mastery level.

Example:
Skill    Mastery
Powerful Attack    100%
Circular Strike    65%
Magic Shield    20%

A skill can be improved by using it.
Skill-learning system inspired by MARDEK:
- A piece of equipment unlocks one or more skills.
- As long as the character is wearing the equipment, they can use those skills.
- By earning mastery points, the character permanently learns certain skills.
- Once learned, these skills remain available even after changing equipment.
This creates a real trade-off between an item’s stats and the skills it allows the character to learn.


## NPC

### NPC domain, with three functional sub-domains:

- NPC Management
Identity, personality, role, location, status and relationships with the player.

- Dialogue Management
Conversations, intentions, narrative memory, topics and trigger events.

- NPC Shops
Catalogues, prices, stock levels, purchases, sales and the economy.


### NPC Management
Each NPC would have a definition independent of the engine:
|Property  |  Example|
|ID    |merchant_aldric|
|Name   | Aldric|
|Role  |  Merchant|
|Personality  |  Gruff but generous|
|Location  |  Valbrume|
|Mood   | Neutral|
|Affinity   | 25|
|Knowledge    | Region, monsters, trade|
|Shop   | shop_aldric|

We distinguish between static data (personality, backstory, role) and dynamic data (mood, affinity, relationships, known events).

This allow for persistent NPCs, whose behaviour evolves as the adventure progresses.

### Dialogue management
We want to avoid a traditional system of entirely pre-written dialogues.

We would have two complementary modes:
- Scripted dialogues: important dialogues, revelations, quest events.
- Dynamic dialogues: free-form conversations driven by the LLM.
Dynamic dialogue would be based on a structured context.
Example:
{
  "npcId": "merchant_aldric",
  "personality": {
    "traits": ["grumpy", "generous"],
    "speakingStyle": "informal"
  },
  "relationship": {
    "affinity": 25,
    "trust": 10
  },
  "worldContext": {
    "currentLocation": "valbrume",
    "mainQuest": "find_the_ancient_relic"
  },
  "conversation": {
    "topic": "forest_creatures",
    "history": []
  }
}

The LLM will also have behavioural rules:
- Do not reveal information unknown to the NPC.
- Do not invent approved quests.
- Do not alter prices.
- Do not award items.
- Respect the character’s personality.
- Maintain consistency with previous conversations.
An interesting point: affinity may change as a result of certain interactions, but this change would be governed by a game rule, not decided at the LLM’s discretion.

### Shop Management
The shops are a fully-fledged economic system.

Features:
- Browsing the catalogue.
- Buying items.
- Selling items.
- Stock management.
- Prices varying by merchant.
- Reputation-based discounts.
- Items available only after certain events.
- Specialised shops.

The purchase must be an atomic transaction: checking the balance, stock and inventory, and debiting the wallet.

In particular, I would create the following services:
- NpcService
- NpcRelationshipService
- DialogueService
- ConversationContextService
- NpcMemoryService
- ShopService
- ShopTransactionService
- NpcPromptService
And the following entities:
- NpcDefinition
- NpcState
- NpcRelationship
- Conversation
- DialogueMessage
- Shop
- ShopCatalog
- ShopStock
- ShopTransaction


### NPC Memory System

#### Three levels of memory
1. Personal memories

What the NPC has personally experienced with the player.
- Past conversations.
- Promises and commitments.
- Favours done.
- Conflicts and betrayals.
- Purchases and negotiations.
- Opinion of the player.

2. Collective memory

Information circulating in the world.
- Rumours.
- Significant events.
- The player’s discoveries.
- Disappearances of characters.
- Changes in regions.
- Information passed between NPCs.

3. Narrative memory

The context used by the LLM to generate coherent dialogues.
- Summary of conversations.
- Relevant information.
- Personality and tone.
- Emotional context.
- Topics not to be disclosed.

#### Example of how it works
Let’s imagine that the player meets Aldric, a merchant in Valbrume.

First visit

The player buys a sword from him.

Aldric records:
- The player is a new customer.
- They are interested in weapons.
- They spent 80 gold coins.

Second visit

The player returns after defeating a group of goblins.

Aldric learns of the event through the collective memory, provided it has been made public.

He may then say:
So, were you the one who cleared out the forest? I’ve heard you did a good job. Business should be back to normal!

Third visit

The player returns after breaking a promise made to Aldric.

Their individual memory influences their reaction:
Well, well, you’re back… I hope you intend to keep your word this time.

The interesting thing is that these reactions aren’t simply pre-written: they’re generated based on the actual context.

#### How does information circulate?
I propose a system for the controlled dissemination of information.

Each event has:
- A visibility level.
- A source.
- A date.
- A list of potential recipients.
- A period of relevance.
- A reliability rating.

Example:
|Event |   Visibility|
|Purchase at Aldric  |  Private|
|Victory against a public boss  |  Regional|
|Discovery of a secret passage  |  Confidential|
|Rescue of a village  |  Public|
|Private conversation with an NPC  |  Private|

NPCs should not automatically be aware of all events.

The information thus spreads through relationships between NPCs:
Player
  |
  v
Aldric (merchant)
  |
  | passes on a rumour
  v
Mira (innkeeper)
  |
  | passes on information
  v
Village guard

Each instance of information being passed on can alter the level of trust placed in that information.

In this way, the world becomes coherent, without all the characters artificially possessing the same knowledge.

## Economy

Each merchant will have their own economic behaviour.

An arms dealer may raise their prices when weapons become scarce. An apothecary may offer discounts if the player has helped them gather herbs.

### Factors influencing prices
I would highlight six factors:
|Factor  |  Influence|
|Base price   | The item’s reference value|
|Supply and demand   | Available stock and demand|
|Reputation  |  The player’s trustworthiness and reputation|
|Global events  |  War, shortages, harvests, disasters|
|Merchant’s profile  |  Specialisation and trading policy|
|Negotiation  |  The character’s skill|

Example:

A merchant normally sells a sword for 100 PO.
- The player has a good reputation: 5% discount.
- Swords are rare: 15% increase.
- A local event is boosting trade: 5% discount.

The final price becomes:
\[
P = 100 x 0.95 x 1.15 x 0.95
\]

104 PO

Initial price : 100 PO

Reputation : −5 %
Rarity : +15 %
Trade event : −5 %

### Supply and demand
Each shop will have:
- Current stock.
- Maximum stock.
- A restocking threshold.
- Demand by item category.
- A restocking frequency.
- A rarity coefficient.

Example:
Item    Stock    Max. stock    Status
Iron sword    1    5    Rare
Healing potion    12    20    Available
Leather armour    0    3    Out of stock

The price will vary depending on the stock level.

We can start with a simple formula:
\[
R = frac{MaxStock - Stock}/ {MaxStock}
\]

Then calculate a scarcity coefficient:
\[
C_r = 1 + alpha(R - 0.5)
\]

Where \(\alpha\) controls the range of variation.

This coefficient will need to be bounded to avoid absurd prices.

### Economics and the living world
This is where collective memory and dynamic economics become particularly interesting.

A few examples:
- A monster attack blocks a trade route.
- Merchants are running short of certain goods.
- Prices rise in isolated villages.
- The player defeats the monsters and restores trade.
- Goods gradually return.
- Merchants reward the player with discounts.
World events thus become economic factors.

The player doesn’t just earn money: they can influence the economy of regions.

### Purchasing and Sales Management
I recommend distinguishing between three concepts:
- ShopCatalog: what the retailer can sell.
- ShopInventory: what they currently have in stock.
- ShopTransaction: what has been bought or sold.
A transaction must retain the price actually paid, even if prices change subsequently.

To avoid inconsistencies, a purchase must be atomic:
1. Check the item’s availability.
2. Calculate and lock in the price.
3. Check the player’s balance.
4. Debit the player.
5. Decrement the stock.
6. Add the item to the inventory.
7. Record the transaction.
8. Publish the corresponding economic event.
Everything must be either validated or cancelled as a single unit.

Price calculations will be carried out on the server side, never by the LLM.