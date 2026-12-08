# 1.4.1 Escape Room

AP Computer Science A team project by **Rudra Goel** ([InfLight1](https://github.com/InfLight1)) and **Sergey** ([mrgrafika](https://github.com/mrgrafika)).

Move a player across a grid to the far right side, avoiding walls and invisible traps and picking up prizes. PLTW provided the graphics (`GameGUI`); we write the player commands and scoring in `EscapeRoom.java`.

![Game board with walls, coins and the player](screenshots/board.png)

**Status:** Both sets of player commands are implemented.

## Run it

Needs a Java JDK. Run from this folder so the images load.

```
javac *.java
java EscapeRoom
```

## Roles

| | Rudra | Sergey |
|---|---|---|
| Features | Running score, move, quit, help, invalid command | Jump, pick up prize, spring trap, replay |
| Code segment to present | Move commands and scoring | Spring trap (`isTrap` check) |
| Video / live demo | Explains his features | Explains his features |

**Pair programming:** whoever owns a feature is the Driver (types, commits, pushes from their own account). The other is the Navigator (reviews and tests). Roles swap with each feature owner.

**Shared:** final testing, screenshots, milestone chart, presentation.

Task status is in [BACKLOG.md](BACKLOG.md).

## Commands

| Command | Short | Action | Owner |
|---|---|---|---|
| `right` `left` `up` `down` | `r` `l` `u` `d` | Move 1 space | Rudra |
| `jump` `jumpleft` `jumpup` `jumpdown` | `jr` `jl` `ju` `jd` | Jump over 1 space | Sergey |
| `pickup` | `p` | Pick up a prize | Sergey |
| `spring` | `s` | Spring the trap under you | Sergey |
| `replay` | | Show final score and steps, then restart the same board at 0 points | Sergey |
| `help` | `?` | List commands (score unchanged) | Rudra |
| `quit` | `q` | End the game | Rudra |

## Scoring

| Event | Points |
|---|---|
| Successful move or jump | +1 |
| Hit a wall or leave the grid | -5 |
| Invalid command | -5 |
| Quit at the far right / before it | +10 / -10 |
| Pick up a prize / nothing there | +10 / -10 |
| Spring a trap / no trap there | +5 / -5 |
| Replay at the far right / before it | +10 / -10 |

## Credits

- `GameGUI.java`, `UserInput.java`, the starter `EscapeRoom.java` and images: PLTW, Copyright (c) 2019.
