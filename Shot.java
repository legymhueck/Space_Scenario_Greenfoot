import greenfoot.*;

public class Shot extends Actor {
    private static final int SPEED = 8;

    public void act() {
        move(SPEED);
        if (hitAsteroid()) {
            return;
        }
        removeIfAtEdge();
    }

    private boolean hitAsteroid() {
        Asteroid asteroid = (Asteroid) getOneIntersectingObject(Asteroid.class);
        if (asteroid != null) {
            World currentWorld = getWorld();
            if (currentWorld instanceof Space space) {
                space.addScore(1);
                currentWorld.removeObject(asteroid);
                currentWorld.removeObject(this);
            }
            return true;
        }
        return false;
    }

    private void removeIfAtEdge() {
        if (getWorld() != null && isAtEdge()) {
            getWorld().removeObject(this);
        }
    }
}
