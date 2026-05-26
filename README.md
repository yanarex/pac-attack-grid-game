# Pac-Attack Grid Game

A Java console implementation of a Pac-Man-style grid game where the player navigates Pac-Man to collect points while ghosts pursue using BFS pathfinding.

## Features

- Grid-based game board read from an input file
- Pac-Man movement via directional commands
- Ghosts move toward Pac-Man each turn using BFS shortest-path logic
- Point collection and game-over detection
- Linked-cell grid structure where each cell holds pointers to its neighbors

## Project Structure

| File | Description |
|------|-------------|
| `HW6.java` | Main class — reads the grid and starts the game loop |
| `PacAttack.java` | Core game logic: movement, ghost AI, BFS pathfinding, grid printing |
| `Cell.java` | Grid cell with neighbor links and state |
| `HW6Extra1.java` | Extended version with additional game rules |
| `Sample_Input_1-4.txt` / `Sample_Input_2-4.txt` | Sample grid input files |

## Requirements

- Java 8 or higher

## Compile & Run

```bash
javac Cell.java PacAttack.java HW6.java HW6Extra1.java
java HW6 Sample_Input_1-4.txt
java HW6Extra1 Sample_Input_1-4.txt
```

## Input File Format

```
<rows> <cols>
|<grid_row>|
...
<commands>
```

**Grid characters:**

| Char | Meaning |
|------|---------|
| `P` | Pac-Man starting position |
| `G` / `H` / `O` | Ghost starting positions |
| `.` | Point (collectible) |
| `#` | Wall |

**Commands (one per line after the grid):** `U`, `D`, `L`, `R`

## Author

Tony Arrington — 2023
