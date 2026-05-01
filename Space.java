import greenfoot.*;
import java.util.Random;

public class Space extends World {

    private static final Random RANDOM = new Random();
    private static final int ASTEROID_MARGIN = 40;
    private static final int SAFE_SPAWN_DISTANCE = 150;

    private int score;
    private boolean gameEnded;
    private boolean explosionInProgress;
    private boolean canRestart = true;

    public Space() {    
        super(800, 600, 1);
        prepare();
        updateScoreDisplay();
    }

    public void act() {
        if (gameEnded) {
            restartIfRequested();
            return;
        }

        if (explosionInProgress) {
            return;
        }

        spawnAsteroidIfNeeded();
    }
    
    public void prepare() {
        addObject(new Rocket(), getWidth() / 6, getHeight() / 2);
        addObject(new Asteroid(), getWidth() - 40, getHeight() / 2);
    }

    public void addScore(int points) {
        if (gameEnded || explosionInProgress) {
            return;
        }

        score += points;
        updateScoreDisplay();
    }

    public void startRocketExplosion(Rocket rocket) {
        if (gameEnded || explosionInProgress || rocket == null || rocket.getWorld() != this) {
            return;
        }

        explosionInProgress = true;
        Boom boom = new Boom();
        addObject(boom, rocket.getX(), rocket.getY());
        removeObject(rocket);
    }

    public void finishExplosion(Boom boom) {
        if (boom != null && boom.getWorld() == this) {
            removeObject(boom);
        }

        explosionInProgress = false;
        endGame();
    }

    public void endGame() {
        if (gameEnded) {
            return;
        }

        gameEnded = true;
        showText("Game Over - Press R to restart", getWidth() / 2, getHeight() / 2);
    }

    private void restartIfRequested() {
        if (Greenfoot.isKeyDown("r")) {
            if (!canRestart) {
                return;
            }

            canRestart = false;
            Greenfoot.setWorld(new Space());
        } else {
            canRestart = true;
        }
    }

    private void spawnAsteroidIfNeeded() {
        if (getObjects(Asteroid.class).isEmpty()) {
            int spawnX = randomSpawnX();
            int spawnY = randomSpawnY();

            while (isTooCloseToRocket(spawnX, spawnY)) {
                spawnX = randomSpawnX();
                spawnY = randomSpawnY();
            }

            addObject(new Asteroid(), spawnX, spawnY);
        }
    }

    private void updateScoreDisplay() {
        showText("Score: " + score, 70, 20);
    }

    private int randomSpawnX() {
        return RANDOM.nextInt(ASTEROID_MARGIN, getWidth() - ASTEROID_MARGIN);
    }

    private int randomSpawnY() {
        return RANDOM.nextInt(ASTEROID_MARGIN, getHeight() - ASTEROID_MARGIN);
    }

    private boolean isTooCloseToRocket(int x, int y) {
        if (getObjects(Rocket.class).isEmpty()) {
            return false;
        }

        Rocket rocket = (Rocket) getObjects(Rocket.class).get(0);
        int deltaX = rocket.getX() - x;
        int deltaY = rocket.getY() - y;
        return deltaX * deltaX + deltaY * deltaY < SAFE_SPAWN_DISTANCE * SAFE_SPAWN_DISTANCE;
    }
}
