import biuoop.DrawSurface;
/**
 * The SpriteCollection class represents a collection of sprites in the game.
 */
public class SpriteCollection {
    // The fields of the class.
    private java.util.List<Sprite> sprites;
    /**
     * Constructor for the SpriteCollection class.
     */
    public SpriteCollection() {
        this.sprites = new java.util.ArrayList<>();
    }
    /**
     * Add a sprite to the collection.
     *
     * @param s is the sprite to add.
     */
    public void addSprite(Sprite s) {
        this.sprites.add(s);
    }
    /**
     * Notify all sprites that time has passed.
     */
    public void notifyAllTimePassed() {
        // Iterate through the list of sprites and call timePassed on each one.
        for (int i = 0; i < this.sprites.size(); i++) {
            this.sprites.get(i).timePassed();
        }
    }
    /**
     * Draw all sprites on the given DrawSurface.
     *
     * @param d is the DrawSurface to draw on.
     */
    public void drawAllOn(DrawSurface d) {
        for (int i = 0; i < this.sprites.size(); i++) {
            this.sprites.get(i).drawOn(d);
        }
    }
    /**
     * Remove a sprite from the collection.
     * @param s is the sprite to remove.
     */
    public void removeSprite(Sprite s) {
        // Remove the sprite from the list of sprites.
        this.sprites.remove(s);
    }
    /**
     * Get the list of sprites.
     * @return the list of sprites.
     */
    public java.util.List<Sprite> getSprites() {
        // Return the list of sprites.
        return this.sprites;
    }
}