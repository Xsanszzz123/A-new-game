# My Game

A small 2D space shooter written in Java (Swing).
Move your ship, shoot the falling aliens, and don't let them get past you.

## How to play

| Key | Action |
|---|---|
| Arrow keys / WASD | Move the ship |
| Space (hold) | Shoot a three-bullet spread |
| R | Restart after game over |

- Each alien you hit is worth **10 points**.
- You have **3 lives**. You lose one when an alien hits you.
- Aliens spawn faster and fall faster as your score goes up.

## How to run

You need Java 17 or newer.

```bash
javac *.java
java Game
```
Run them from the project folder so the game can find `bullet.png` and, if present, `player.png`.

## Files

All game files are in the project folder.

| File | What it does |
|---|---|
| `Game.java` | Opens the window and starts the game |
| `GamePanel.java` | Game loop, keyboard input, enemy spawn timing, collisions, score, lives, game over |
| `Player.java` | The player's ship, movement, and circular hitbox |
| `Bullet.java` | Angled, color-customizable bullets fired by the player |
| `Enemy.java` | Abstract enemy behavior |
| `DroppingEnemy.java` | Falling alien behavior and its spawn logic |
| `oiia-cat.gif` | Animated image used for dropping enemies |
| `bullet.png` | Bullet image |
| `player.png` | Optional player image |
