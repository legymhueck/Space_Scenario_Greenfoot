import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Boom extends Actor {
    private static final int START_DIVISOR = 3;
    private static final int SCALE_STEP = 12;
    private static final int ANIMATION_STEPS = 6;

    private final GreenfootImage originalImage;
    private final int baseWidth;
    private final int baseHeight;
    private int animationStep;
    
    public Boom() {
        originalImage = new GreenfootImage("boom.png");
        baseWidth = Math.max(1, originalImage.getWidth() / START_DIVISOR);
        baseHeight = Math.max(1, originalImage.getHeight() / START_DIVISOR);
        updateScale();
    }
    
    public void act() {
        animationStep++;
        if (animationStep > ANIMATION_STEPS) {
            World currentWorld = getWorld();
            if (currentWorld instanceof Space space) {
                space.finishExplosion(this);
            }
            return;
        }

        updateScale();
    }

    private void updateScale() {
        GreenfootImage scaledImage = new GreenfootImage(originalImage);
        int width = baseWidth + animationStep * SCALE_STEP;
        int height = baseHeight + animationStep * SCALE_STEP;
        scaledImage.scale(width, height);
        setImage(scaledImage);
    }
}
