# Space Scenario - Greenfoot Game

A classic arcade-style space shooter game built with Greenfoot, where the player controls a rocket ship and must destroy incoming asteroids.

## Game Overview

In **Space Scenario**, you pilot a rocket through an endless barrage of asteroids. Destroy incoming asteroids to increase your score, but don't let them hit you! The game ends when an asteroid collides with your rocket.

## Game Objects

### Rocket

- The player-controlled spaceship
- Spawns on the left side of the screen
- Can be rotated to aim in any direction
- Fires shots from the nose of the ship
- Game ends if an asteroid collides with the rocket

### Asteroid

- Enemy objects that move toward the player
- Spawns on the right side of the screen
- Random speed between 2-4 pixels per frame
- Wraps around screen edges when reaching boundaries
- Destroyed when hit by a shot
- Instantly ends the game if it touches the rocket

### Shot

- Projectiles fired from the rocket
- Travels at 8 pixels per frame in the direction the rocket is facing
- Destroyed when hitting an asteroid or reaching screen edge
- Awards 1 point when destroying an asteroid

### Boom

- Explosion animation that plays when the rocket is destroyed
- Grows in size over 6 animation steps
- Ends the game after the animation completes

## Controls

| Key | Action |
| ----- | -------- |
| **LEFT ARROW** | Rotate rocket counterclockwise |
| **RIGHT ARROW** | Rotate rocket clockwise |
| **UP ARROW** | Move forward |
| **DOWN ARROW** | Move backward |
| **SPACE** | Fire shot |
| **R** | Restart game (after game over) |

## Gameplay Mechanics

### Spawning

- The first asteroid spawns in the preparation phase on the right side of the world
- After destroying an asteroid, a new one spawns at a random location
- New asteroids spawn at a safe distance from the rocket (at least 150 pixels away)

### Movement

- The rocket moves smoothly with keyboard input
- Asteroids move continuously in their spawn direction
- Both the rocket and asteroids can move off-screen and wrap around to the opposite side

### Collision Detection

- **Asteroid + Shot**: Asteroid is destroyed, player gains 1 point
- **Asteroid + Rocket**: Rocket is destroyed, explosion animation plays, game ends

### Explosion Animation

- When the rocket is hit, a boom animation plays at the collision point
- The explosion grows progressively larger over several frames
- After the animation completes, the game ends

## Scoring System

- **+1 point** for each asteroid destroyed
- Score is displayed at the top of the screen
- Score is frozen when an explosion is in progress or the game has ended

## Game Flow

1. **Game Start**: Rocket appears on the left, first asteroid appears on the right
2. **Active Play**: Player controls rocket and shoots asteroids. Each destroyed asteroid increments score and spawns a new asteroid
3. **Asteroid Spawning**: New asteroids continuously spawn at random locations (safe distance from rocket)
4. **Collision**: When an asteroid hits the rocket:
   - Explosion animation plays at collision point
   - Rocket is removed from the world
   - Game ends with "Game Over" message
5. **Restart**: Press **R** to restart and play again

## Technical Details

- **World Size**: 800 x 600 pixels
- **Frame Rate**: Standard Greenfoot refresh rate
- **Safe Spawn Distance**: 150 pixels from rocket
- **Asteroid Margin**: 40 pixels from world edges for boundary wrapping
- **Shot Speed**: 8 pixels per frame
- **Asteroid Speed Range**: 2-5 pixels per frame (random)
- **Explosion Duration**: 6 animation steps

## How to Play

1. Start the game
2. Use arrow keys to navigate and orient your rocket
3. Press SPACE to shoot asteroids
4. Avoid letting asteroids touch your rocket
5. Try to get the highest score possible before being hit
6. Press R to restart after game over

## Development

This game is built using:

- **Greenfoot**: A graphical Java framework for educational game development
- **Java**: Core game logic and physics
- **Image Assets**: boom.png explosion animation and sprite images

Enjoy the game!

## License

Original Java source files authored by MicLeh are licensed under MIT
(see [LICENSE-CODE](LICENSE-CODE)). Images and other third-party assets are
excluded and retain their respective rights.
