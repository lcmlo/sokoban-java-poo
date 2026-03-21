# Sokoban OOP Implementation

## Project Overview
This repository contains a Java-based implementation of the classic puzzle game **Sokoban**. It was developed for the **Object-Oriented Programming** (Programação Orientada para Objetos) course during the **2nd year** of the BSc in Computer Engineering at Iscte.

The project emphasizes core OOP principles such as inheritance, polymorphism, and encapsulation to manage a grid-based game world with diverse interacting entities.

<img width="742" height="766" alt="image" src="https://github.com/user-attachments/assets/f5f72d85-c606-4d52-ab8c-f7b1ed352e74" />

> **Note on Language**: As this was an academic project for a Portuguese university, the source code (class names, variables, and comments) is written in **Portuguese**.

## Team Members
* Afonso Valente (110899)
* Luís Lourenço (110942)

## Key Features
* **Custom Interaction Interfaces**: Entities implement specific behaviors through interfaces like `Empurravel` (Pushable) and `Consumivel` (Consumable).
* **Energy Management**: The main character (`Empilhadora`) consumes energy for every move and push, requiring strategic pathfinding and battery collection.
* **Persistent Leaderboard**: Scores are calculated based on moves and energy, with the top 3 rankings saved to a local file.
* **Dynamic Level Loading**: Supports multiple levels loaded from text files.

## Level Extensibility & Configuration
The game engine is designed to be easily expandable. Adding new challenges is a straightforward two-step process:

1. **Create the Level File**: Add a new text file (e.g., `level7.txt`) to the root directory following the character-map convention (e.g., `#` for walls, `C` for crates).
2. **Update the Engine**: In the `GameEngine.java` class, simply increment the `NUM_LEVELS` constant to include the new file in the game loop.

This modular approach allows for rapid prototyping of new puzzles without modifying the core movement or interaction logic.
## Technical Architecture
* **Language**: Java 17+
* **Graphics**: Iscte GUI Engine (based on Swing)
* **Pattern**: Follows a Model-View-Controller (MVC) inspired approach where the `GameEngine` orchestrates the game state updates and rendering.

## How to Run
1. Run `Main.java` located in the `pt.iscte.poo.sokobanstarter` package.
