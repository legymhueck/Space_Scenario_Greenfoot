import greenfoot.*;
import java.util.Random;

public class Asteroid extends Actor {

    private static final Random RANDOM = new Random();
    private final int speed;

    public Asteroid() {
        speed = RANDOM.nextInt(2, 5);
        setRotation(RANDOM.nextInt(360));
    }

    public void act() {
        move(speed);
        hitRocket();
        wrapAtEdge();
    }    

    private void hitRocket() {
        Rocket rocket = (Rocket) getOneIntersectingObject(Rocket.class);
        if (rocket == null) {
            return;
        }

        World currentWorld = getWorld();
        if (currentWorld instanceof Space space) {
            space.startRocketExplosion(rocket);
        }
    }

    private void wrapAtEdge() {
        World world = getWorld();
        if (world == null) {
            return;
        }

        int x = getX();
        int y = getY();

        if (x <= 0) {
            setLocation(world.getWidth() - 1, y);
        } else if (x >= world.getWidth() - 1) {
            setLocation(0, y);
        }

        if (y <= 0) {
            setLocation(getX(), world.getHeight() - 1);
        } else if (y >= world.getHeight() - 1) {
            setLocation(getX(), 0);
        }
    }
}
