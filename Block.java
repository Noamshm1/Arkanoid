import biuoop.DrawSurface;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The Block class represents a rectangular block in the game.
 */
public class Block implements Collidable, Sprite, HitNotifier {
    // The fields of the class.
    private List<HitListener> hitListeners = new ArrayList<HitListener>();
    private Rectangle rectangle;
    private Color color;
    /**
     * Constructor for the Block class.
     * @param rectangle the rectangle representing the block
     * @param color the color of the block.
     */
    public Block(Rectangle rectangle, Color color) {
        this.rectangle = rectangle;
        this.color = color;
    }
    /**
     * Get the collision rectangle of the block.
     *
     * @return the rectangle representing the block
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this.rectangle;
    }
    /**
     * Get the color of the block.
     *
     * @return the color of the block
     */
    public Color getColor() {
        return this.color;
    }
    /**
     * Set the rectangle of the block.
     * @param rectangle the new rectangle representing the block
     */
    public void setRectangle(Rectangle rectangle) {
        this.rectangle = rectangle;
    }
    /**
     * Notify the object that we collided with it at collisionPoint with a given velocity.
     * The return is the new velocity expected after the hit (based on the force the object inflicted on us).
     * @param hitter is the ball that hit the block
     * @param collisionPoint  the point of collision
     * @param currentVelocity the current velocity of the object
     * @return the new velocity after the hit
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        // Get the current velocity components
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();
        // Get the sides of the rectangle
        Line[] sides = rectangle.getSides();
        // Check if collision is close to left or right side
        if (sides[2].onSegment(collisionPoint) || sides[3].onSegment(collisionPoint)) {
            dx = -dx;
        }
        // Check if collision is close to top or bottom side
        if (sides[0].onSegment(collisionPoint) || sides[1].onSegment(collisionPoint)) {
            dy = -dy;
        }
        // Notify hit listeners about the hit event, if the ball's color is not the same as the block's color.
        if (!ballColorMatch(hitter)) {
            this.notifyHit(hitter);
        }
        // If the object is a block, change the color of the ball to the block's color.
        if (this.rectangle.getTopLeft().getY() != 565 && this.rectangle.getTopLeft().getY() != 0
        && this.rectangle.getTopLeft().getY() != 580 && this.rectangle.getTopLeft().getX() != 0
                && this.rectangle.getTopLeft().getX() != 780) {
            hitter.setColor(this.getColor());
        }
        // Return the new updated velocity.
        return new Velocity(dx, dy);
    }
    /**
     * Draw the block on the given surface.
     *
     * @param surface the surface to draw on
     */
    public void drawOn(DrawSurface surface) {
        // Set the color of the block.
        surface.setColor(color);
        // Get the rectangle of the block.
        Rectangle r = getCollisionRectangle();
        // Draw the rectangle on the surface.
        surface.fillRectangle(
                (int) r.getUpperLeft().getX(),
                (int) r.getUpperLeft().getY(),
                (int) r.getWidth(),
                (int) r.getHeight()
        );
        // Draw the outline of the rectangle.
        surface.setColor(Color.BLACK);
        surface.drawRectangle(
                (int) r.getUpperLeft().getX(),
                (int) r.getUpperLeft().getY(),
                (int) r.getWidth(),
                (int) r.getHeight()
        );
    }
    /**
     * Notify the block that time has passed.
     * This method is part of the Sprite interface.
     */
    @Override
    public void timePassed() {
        // Currently, this method does nothing.
    }
    /**
     * Add the block to the game.
     *
     * @param g the game to add the block to
     */
    public void addToGame(Game g) {
        // Add the block to the game.
        g.addSprite(this);
        g.addCollidable(this);
    }
    /**
     * Remove the block from the game.
     * @param game is the game to remove the block from
     */
    public void removeFromGame(Game game) {
        // Remove the block from the game.
        game.removeSprite(this);
        game.removeCollidable(this);
    }
    /**
     * A method that checks if the color of the block matches the color of the given ball.
     * @param ball the ball to check if his color matches the block's color.
     * @return true if the colors match, false otherwise.
     */
    public boolean ballColorMatch(Ball ball) {
        // Check if the color of the block matches the color of the ball.
        return this.color.equals(ball.getColor());
    }

    /**
     * A method that notifies all registered hit listeners about a hit event.
     * @param hitter is the ball that hit the block.
     */
    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<HitListener>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }
    /**
     * Add a hit listener to the block.
     * @param hl is the hit listener to add
     */
    public void addHitListener(HitListener hl) {
        // Add the hit listener to the list of hit listeners.
        this.hitListeners.add(hl);
    }
    /**
     * Remove a hit listener from the block.
     * @param hl is the hit listener to remove
     */
    public void removeHitListener(HitListener hl) {
        // Remove the hit listener from the list of hit listeners.
        this.hitListeners.remove(hl);
    }
}
