/**
 * An interface representing an object that can be collided with.
 */
public interface Collidable {
    /** Returns the "collision shape" of the object.
     * @return the rectangle representing the collision shape.
     */
    Rectangle getCollisionRectangle();
    /**
     * Notify the object that we collided with it at collisionPoint with a given velocity.
     * The return is the new velocity expected after the hit (based on the force the object inflicted on us).
     * @param hitter is the ball that hit the object.
     * @param collisionPoint is the point of collision.
     * @param currentVelocity is the current velocity of the object of the ball.
     * @return the new velocity after the hit.
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}
