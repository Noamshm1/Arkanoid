import biuoop.DrawSurface;
/**
 * The Sprite interface represents a drawable object in the game.
 */
public interface Sprite {
    /**
     * Draw the sprite to the screen.
     * @param d is the DrawSurface object to draw on.
     */
    void drawOn(DrawSurface d);
    /**
     * Notify the sprite that time has passed.
     */
    void timePassed();
}
