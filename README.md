# Space Invader

A small vertical space shooter made with [libGDX](https://libgdx.com/) (Java), used as an OOP example for a libGDX presentation.

## Overview

You control a spaceship at the bottom of the screen. Aliens fall from the top in a zigzag, in random colors and sizes. Each hit makes an alien shrink until it disappears in a particle explosion. If an alien touches your ship, the game restarts. The game runs over an animated star field, with sound effects and background music.

The code follows the libGDX structure (`Game` + `Screen`s, texture atlas, asset manager) and shows the main OOP concepts: an abstract `Entity` class with inheritance and polymorphism, composition in `GameWorld`, inner classes, and object pools.

## Run

```
gradlew.bat lwjgl3:run        # Windows
./gradlew lwjgl3:run          # macOS / Linux
```

Controls: arrow keys or WASD to move, Space to shoot.

After adding or changing images in `graphics/images/`, rebuild the texture atlas:

```
gradlew.bat texturePacker
```

## Classes (`core/src/main/java/com/emg/sinvader`)

| Class | Role |
|---|---|
| `SpaceInvader` | Main class (`extends Game`), holds camera, viewport, batch and asset manager |
| `SpaceInvaderAssetManager` | Loads the texture atlas and background music |
| `Constants` / `GameConfig` | Game settings (world size, speeds, colors...) |
| `screens/LoadingScreen`, `HomeScreen`, `GameScreen` | Game screens (`implements Screen`) |
| `background/BackgroundHelper` | Draws the background for the screens |
| `background/StarField` | Animated star field, inner class `Star extends Sprite` |
| `entities/GameWorld` | Holds the ship, aliens and explosions, handles collisions and game over |
| `entities/Entity` | Abstract parent class: position, size, animation, hitbox, `render()` |
| `entities/Ship` | Player ship (`extends Entity`), shoots `Bullet`s from a pool |
| `entities/Alien` | Enemy (`extends Entity`), falls in a zigzag and shrinks when hit |
| `entities/Explosion` | Particle explosion, recycled with a `Pool` |
| `sounds/SoundHelper` | Plays sound effects (singleton) |

## Class diagram

```
Entity (abstract)
 ├── Ship  ── Bullet (pooled)
 └── Alien

GameWorld ── Ship, Alien[], Explosion[] (pooled)
```

## Improvement ideas

- **Health bar and game over screen**: the ship has HP shown in a bar; each alien hit removes HP, and at 0 a Game Over screen shows the score with a restart option.
- **Score and difficulty**: destroying aliens gives points; at score thresholds, aliens fall faster, spawn more often and need more hits to destroy.
- **Bonus items**: falling items the ship can pick up (an `Item` subclass of `Entity`):
  - HP refill
  - spread shot (bullets in all directions)
  - double damage
  - shield
- **Pause screen**: pause the game with a key (e.g. Escape or P) and resume or quit from a menu.
- **Launcher**: package the game as a standalone executable (runnable jar with `lwjgl3:jar`, or a native installer) so it runs without an IDE.
