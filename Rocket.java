import greenfoot.*;

public class Rocket extends Actor {

    private boolean canShoot = true;

    public void act() {
        movement();
        shoot();
    }    

    private void shoot() {
        if (Greenfoot.isKeyDown("space")) {
            if (!canShoot) {
                return;
            }

            Shot shot = new Shot();

            // Spawn the shot at the rocket nose instead of its center.
            int offset = getImage().getWidth() / 2;
            double angle = Math.toRadians(getRotation());
            int spawnX = getX() + (int) Math.round(Math.cos(angle) * offset);
            int spawnY = getY() + (int) Math.round(Math.sin(angle) * offset);
            getWorld().addObject(shot, spawnX, spawnY);

            shot.setRotation(getRotation());

            canShoot = false;
        } else {
            canShoot = true;
            
        }
    }
    
    private void movement() {
        if (Greenfoot.isKeyDown("left")) {
            turn(-5);
        }
        if (Greenfoot.isKeyDown("right")) {
            turn(5);
        }
        if (Greenfoot.isKeyDown("up")) {
            move(5);
        }
        if (Greenfoot.isKeyDown("down")) {
            move(-5);
        }
    }

}
