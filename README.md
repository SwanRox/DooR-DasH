# DooR DasH: Scarer vs Laugher

[![build](https://github.com/SwanRox/DooR-DasH/actions/workflows/build.yml/badge.svg)](https://github.com/SwanRox/DooR-DasH/actions/workflows/build.yml)
![Java 17](https://img.shields.io/badge/Java-17-F89820)
![JavaFX](https://img.shields.io/badge/JavaFX-17-0073B6)
![Maven](https://img.shields.io/badge/build-Maven-C71A36)

A two-player strategy board game written in Java and JavaFX, inspired by *Monsters, Inc.* Two monsters race across a 100-cell board, collecting energy from doors and using cards and powerups to slow each other down.

Built by a team of four for the Programming II course at the German International University (GIU) in Cairo.

![Game board](docs/screenshots/board.png)

| Main menu | Pick your side | Drawing a card |
| :---: | :---: | :---: |
| ![Main menu](docs/screenshots/menu.jpg) | ![Pick your side](docs/screenshots/pick-side.jpg) | ![Drawing a card](docs/screenshots/card.png) |

## Highlights

- **Game engine separate from the interface.** The rules live in `game.engine` and never touch JavaFX, so they can be tested without opening a window.
- **Polymorphism instead of type checks.** Every monster, card and cell type overrides its own behaviour, so the turn logic treats them all the same way.
- **Data-driven setup.** Monsters, cards and cells load from CSV files, so stats can be rebalanced without touching the code.
- **Tested.** 167 JUnit tests cover the engine and run on every push.

## Getting started

### Run from source

You need a Java Development Kit (JDK), version 17 or newer, and [Maven](https://maven.apache.org/). Maven downloads JavaFX for you.

```bash
git clone https://github.com/SwanRox/DooR-DasH.git
cd DooR-DasH
mvn javafx:run
```

Run the tests with `mvn test`.

### Download for Windows

1. Install [Liberica JDK 17](https://bell-sw.com/pages/downloads/?version=java-17), choosing the **Full JDK** package, and keep the default install path. The Full package includes JavaFX; the standard one does not.
2. Download `DoorDash_Game.zip` from the [latest release](https://github.com/SwanRox/DooR-DasH/releases/latest) and extract it.
3. Double-click `Play.bat`.

## How to play

Land **exactly** on Boo's Door (cell 99) with at least **750 energy**. If you overshoot, you wrap around to the start of the board and collect a **250 energy** bonus.

Each turn, you can spend 200 energy on your monster's powerup, then roll the dice and trigger whatever cell you land on. If the opponent is already there, the move is cancelled and you roll again.

### Monsters

| Type | Passive | Powerup (200 energy) |
| :--- | :--- | :--- |
| **Dasher** | Moves 2× the roll | Moves 3× the roll for 3 turns |
| **Dynamo** | All energy gains and losses are doubled | Freezes the opponent for 1 turn |
| **MultiTasker** | Moves ½ the roll, +200 on every energy change | Moves at normal speed for 2 turns |
| **Schemer** | +10 on every energy change | Steals 10 energy from every other monster |

### Cells

| Cell | Effect |
| :--- | :--- |
| **Door** | Gives energy to your team if it matches your role, drains it if not. Works once. |
| **Conveyor belt** | Carries you forward |
| **Contamination sock** | Sends you back and costs 100 energy |
| **Card** | Draws a random card |
| **Monster** | Same role: free powerup. Opposite role: swaps energy if you have more. |

### Cards

| Card | Effect |
| :--- | :--- |
| **Swapper** | Swaps positions with the opponent if you are behind |
| **Shield** | Blocks your next energy loss |
| **Energy steal** | Takes 50 or 100 energy from the opponent |
| **Start over** | Sends you or the opponent back to cell 0 |
| **Confusion** | Swaps both monsters' roles for 2 or 3 turns |

## Project structure

```text
src/main/java/game/engine/
├── Game.java, Board.java   turn flow, movement, win condition
├── monsters/               abstract Monster and its 4 types
├── cells/                  doors, conveyors, socks, cards, monsters
├── cards/                  abstract Card and its 5 types
├── dataloader/             CSV parsing
├── exceptions/             invalid moves, low energy, bad CSV files
└── gui/                    JavaFX controllers
src/main/resources/         CSV data, FXML layouts, images, music
src/test/java/              JUnit tests
```

## Team

- **Zyad Amr Alsayed** ([@SwanRox](https://github.com/SwanRox))
- **Mohammed Hassan ElSayed** ([@Mohassan84](https://github.com/Mohassan84))
- **Anas Ossama Mohamed** ([@AnasMuharram](https://github.com/AnasMuharram))
- **Mohsen Mohamed Khafagy** ([@CorporalChicken](https://github.com/CorporalChicken))

Most of the tests were provided by the course staff.

---

*A non-commercial student project, not affiliated with Disney or Pixar. Monsters, Inc. and its characters belong to their owners.*
