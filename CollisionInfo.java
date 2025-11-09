/**
 * CollisionInfo class represents information about a collision event.
 */
public class CollisionInfo {
    // The fields of the class.
    private Point collisionPoint;
    private Collidable collisionObject;
    /**
     * Constructor for the CollisionInfo class.
     *
     * @param collisionPoint  the point of collision
     * @param collisionObject the collidable object involved in the collision
     */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
        this.collisionPoint = collisionPoint;
        this.collisionObject = collisionObject;
    }
    /** The point at which the collision occurs.
     * @return the point of collision.
     */
    public Point collisionPoint() {
        return this.collisionPoint;
    }
    /** The collidable object involved in the collision.
     * @return the collidable object.
     */
    public Collidable collisionObject() {
        return this.collisionObject;
    }
}
