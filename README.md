# ICMon

> A 2D adventure game with turn-based battles, inspired by Pokémon and written in Java.

## Overview

You start at home and set out to become an ICMon trainer. Along the way you meet Professor Oak, receive your first Pokémon, collect the ICBall and battle trainers, ending with a showdown against your rival, Garry.

## Features

- Several connected areas, including a town, lab, shop, house and arena
- Story driven by events and dialogue
- Turn-based battles that pause the rest of the game
- A growing Pokémon collection

Features added beyond the assignment:

- **Event manager** that tracks new, active and completed events in one place
- **Two areas:** GhostTown and the shop assistant's bedroom
- **Two Pokémon:** Charizard, which you can collect, and a decorative Pikachu
- **Motorbike animation** that you can switch on and off

| Action | Key |
|---|---|
| Move | Arrow keys |
| Talk or continue dialogue | `Space` |
| Interact or collect an item | `L` |
| Choose a battle action | `←` `→`, then `Enter` |
| Switch the motorbike on or off | `B` |

## Tech Stack

Java 17, Maven, Swing

## How to Run

```bash
git clone https://github.com/nehachak1/ICMon.git
```

1. Open the folder in IntelliJ IDEA as a Maven project, using JDK 17 or later.
2. Let Maven download the dependencies.
3. Run `icmon/src/main/java/ch/epfl/cs107/Play.java`.

## Project Structure

```text
├── icmon/            the game
│   ├── src/          areas, actors, events and battles
│   ├── Conception.md design notes
│   └── HELP.md       gameplay guide
├── game-engine/      engine provided by the course
└── tutos/            course tutorials
```

## Course Context

Built for **CS-107 Introduction to Programming** at EPFL, on top of the course's game engine.
