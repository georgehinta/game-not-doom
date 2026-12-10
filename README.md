# Tower Unlock (GameNotDoom)

A top-down Java maze game. Collect keys, open the barrier and reach the exit before the spiders catch you. Written from scratch in Java Swing, no game engine.

Team project for CMPT 276 (Introduction to Software Engineering) at SFU, Spring 2023, by George, Peter, David and Aidan. After the course I added three more levels and a level-to-level progression system (see [What I added after the course](#what-i-added-after-the-course)).

<img src="docs/level1.png" width="420"/> <img src="docs/level2.png" width="420"/>

## How to play

- **WASD** to move, **Esc** to pause.
- Pick up **keys**. Three keys open a **barrier**. The green **bonus** gem counts as three keys.
- **Traps** take a heart. A **spider** that touches you ends the run.
- Reach the gold **exit** tile to clear the level. **Enter** goes to the next one.
- On game over, **Enter** retries the level you died on.

| Level | Name | Spiders |
|---|---|---|
| 1 | The Tower (the original course level) | 2 |
| 2 | The Moat | 2 |
| 3 | Twin Halls | 3 |
| 4 | Spider Nest | 3, twice as fast |

Your score and time carry over from level to level, and you get one heart back after each clear.

## Run it

Needs Java 11 or newer and Maven.

```bash
git clone https://github.com/georgehinta/game-not-doom
cd game-not-doom/game
mvn compile exec:java -Dexec.mainClass="main.Main"   # play
mvn test                                              # 20 JUnit tests
```

## What I built

This was a four-person project. My part was the base of the game: the window and launcher, the game loop, keyboard input, player movement and sprites, and the tile system that loads and draws the map. I also wrote the tests for the item setter and the tile manager.

The rest of the team:

- **Peter**: the spiders and their pathfinding (breadth-first search toward the player), collision checking, and the collision tests
- **David**: the on-screen UI (hearts, keys, timer, pause, victory and game over), item pickups and scoring, and the player and pickup tests
- **Aidan**: the UI mockups and UML diagram in `design/`, plus work on the player and screen

## What I added after the course

- **Levels 2 to 4**, each a plain text file in `game/src/main/resources/levels/`.
- **Progression:** a level-clear screen, score and time that carry over, a heart back after each level, faster spiders in the last level, and retry on game over.
- **`LevelLoader.java`**, which reads the level files and checks them (20 by 20, walls round the edge, one start, one exit, enough keys for every barrier).
- **`levelTest.java`**, 6 tests. One of them walks every level file and checks that each key can be reached and that the exit can only be reached through the barrier.

Level 1 is still the team's original map and item layout. The original 14 tests pass unchanged. Where I touched team code, the new lines are marked `Added after the course`, and nothing the team wrote was deleted.

<img src="docs/level-clear.png" width="420"/> <img src="docs/level4.png" width="420"/>

## Add your own level

Make `level5.txt` next to the others. The game and the tests pick it up automatically:

```text
// comments start with //
name My Level
spider_speed 1
map
####################
#P.................#
#..................#
...   (20 rows of 20 characters)
#...............B.V#
####################
```

| Character | Meaning |
|---|---|
| `#` `~` `.` | wall, water, grass |
| `P` | player start (exactly one) |
| `V` | exit (exactly one) |
| `K` | key |
| `B` | barrier, opens with 3 keys |
| `T` | trap |
| `*` | bonus gem, worth 3 keys |
| `S` | spider |

Run `mvn test` afterwards. If the level can't be finished, the test says which key or exit can't be reached.

## Repo layout

```text
game/                Maven project
  src/main/java/
    main/            window, game loop, screen, UI, input, collisions, item setter, level loader
    entity/          player and the shared entity base
    enemy/           spider
    item/            keys, barrier, trap, bonus, exit, hearts
    tile/            tile images and the map
  src/main/resources/
    maps/map1.txt    level 1
    levels/          levels 2 and up
  src/test/java/     JUnit tests
design/              phase 1 use cases, UI mockups, UML and the first class sketch
Documents/           phase 2 report
Pieces & Square/     early phase 1 class skeletons
docs/                screenshots for this README
```

## Notes

- The commit history is the team's real history. Teammates are credited by first name only, and build output and IDE files were removed from it.
- The two code review write-ups are not included because they had full names on them.
