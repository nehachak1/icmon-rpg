# ICMon

ICMon is a 2D adventure and turn-based battle game inspired by Pokémon. Players explore the game world, interact with characters, complete quests, collect Pokémon, and battle rival trainers on their journey to become an ICMon Trainer.

## Overview

The adventure begins in the protagonist's house, where they receive guidance from the ICShopAssistant and Professor Oak. Players explore different areas, collect Pokémon, engage in trainer battles, and ultimately face their rival Garry in a final showdown.

The game combines exploration, quest progression, NPC interactions, Pokémon collection, and strategic turn-based combat.

---

## Features

### Exploration
- Navigate through multiple interconnected areas.
- Discover hidden locations and new environments.
- Interact with NPCs and objects throughout the world.

### Quest System
- Receive objectives from Professor Oak and other NPCs.
- Follow quest progression through dialogue and interactions.
- Collect important items required to advance the story.

### Turn-Based Battles
- Battle rival trainers.
- Manage Pokémon health points (HP).
- Win battles to progress through the storyline.

### Pokémon Collection
- Receive your first Pokémon from Professor Oak.
- Unlock additional Pokémon by exploring the world and winning battles.
- Build your collection throughout the adventure.

---

## Game Controls

| Action | Key |
|----------|----------|
| Move Character | Arrow Keys |
| Interact / Dialogue | Space |
| Interact / Collect Items | L |
| Toggle Motorbike Sprite | B |

---

## Storyline

### Beginning the Journey
The protagonist starts inside their home and meets the ICShopAssistant, who directs them toward Professor Oak's laboratory.

### Meeting Professor Oak
Professor Oak introduces the protagonist to the world of ICMon and provides their first Pokémon.

### Finding the ICBall
Players explore the world while receiving guidance from NPCs to locate and collect the ICBall.

### Trainer Battles
Throughout the adventure, the protagonist encounters rival trainers and participates in turn-based battles.

### Final Showdown
The story culminates in a battle against Garry, the protagonist's rival. Victory marks the successful completion of the journey.

---

## Main Characters

### Protagonist
The player-controlled character whose goal is to become a successful ICMon Trainer.

### Professor Oak
A Pokémon expert who guides the player, provides their first Pokémon, and introduces the quest system.

### Garry
The protagonist's rival and final opponent.

### ICShopAssistant
Provides directions, hints, and assistance throughout the game.

---

## New Features Added

### New Pokémon

#### Pikachu
- Located inside the shop.
- Decorative NPC.
- Can be interacted with but cannot be collected.

#### Charizard
- Located in GhostTown.
- Can be collected and added to the player's Pokémon roster.

---

### New Areas

#### Bedroom
- Personal area belonging to the ICShopAssistant.

#### GhostTown
- New explorable town accessible from the left exit of the main town.
- Contains unique scenery and dialogue.
- Features a collectible Charizard.

---

### New Dialogue System

A new dialogue event was added:

```text
Pokemon added to your collection!
```

This message appears whenever the player wins a battle and obtains a new Pokémon.

---

### Motorbike Animation

A new movement animation was introduced:

- The player can ride a motorbike while moving on land.
- The motorbike sprite can be toggled using the **B** key.
- Provides an alternative visual appearance during exploration.

---

## Technical Improvements

### Event Manager

An Event Manager was implemented to centralize event handling.

Responsibilities:

- Track active events
- Register new events
- Remove completed events
- Coordinate event execution

This replaces the need for separate registration and unregistration systems.

### Pause Menu and Fight Events

A custom pause system was implemented using:

```text
SuspendWithEvent(FightEvent)
```

When a battle starts:

1. Active events are suspended.
2. The battle event is executed.
3. Suspended events resume after the battle ends.

This ensures smooth transitions between exploration and combat.

---

## Project Structure

```text
ICMon
├── Areas
│   ├── Town
│   ├── GhostTown
│   ├── Laboratory
│   ├── Shop
│   └── Bedroom
│
├── Characters
│   ├── Protagonist
│   ├── Professor Oak
│   ├── Garry
│   └── ICShopAssistant
│
├── Pokemon
│   ├── Pikachu
│   └── Charizard
│
├── Events
│   ├── EventManager
│   ├── FightEvent
│   └── QuestEvents
│
└── Battles
```

---

## Technologies

- Java
- Object-Oriented Programming
- Event-Driven Architecture
- Sprite Animation System
- Turn-Based Combat Mechanics

---

## Learning Objectives

- Game Development
- Event Management Systems
- NPC Interaction Design
- Turn-Based Battle Systems
- State Management
- Object-Oriented Programming
- Quest and Dialogue Systems

---

## Gameplay Goal

Explore the world, complete quests, collect Pokémon, defeat rival trainers, and overcome Garry in the final battle to become a true ICMon Trainer.
