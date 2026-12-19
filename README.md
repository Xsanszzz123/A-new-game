# My Game

A small 2D space shooter written in Java (Swing).
Move your ship, shoot the falling aliens, and don't let them get past you.

![Gameplay](a_new_game_control/screenshots/gameplay.gif)

## How to play

| Key | Action |
|---|---|
| Arrow keys / WASD | Move the ship |
| Space (hold) | Shoot |
| R | Restart after game over |

- Each alien you hit is worth **10 points**.
- You have **3 lives**. You lose one when an alien hits your ship or reaches the bottom of the screen.
- Aliens spawn faster and fall faster as your score goes up.

## How to run

You need Java 17 or newer.

```bash
cd a_new_game_control
javac *.java
java Game
```

Run them from inside the `a_new_game_control` folder so the game can find `bullet.png`.

## Files

All game files are in the `a_new_game_control` folder.

| File | What it does |
|---|---|
| `Game.java` | Opens the window and starts the game |
| `GamePanel.java` | Game loop, keyboard input, spawning, collisions, score, lives, game over |
| `Player.java` | The player's ship and its movement |
| `Bullet.java` | Bullets fired by the player (drawn with `bullet.png`) |
| `Enemy.java` | The falling aliens |
| `bullet.png` | Bullet image |
| `web/index.html` | Browser version of the same game. Open it in any browser to play |

## Screenshots

![In game](a_new_game_control/screenshots/screenshot.png)
![Game over](a_new_game_control/screenshots/gameover.png)
