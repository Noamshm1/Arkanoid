/**
 * GameEnvironment class represents the environment of the game.
 */
public class GameEnvironment {
    // The field of the class.
    private java.util.List<Collidable> collidables;
    /**
     * Constructor for the GameEnvironment class.
     * Initializes an empty list of collidables.
     */
    public GameEnvironment() {
        this.collidables = new java.util.ArrayList<>();
    }
    /**
     * Add the given collidable to the environment.
     * @param c the collidable to add.
     */
    public void addCollidable(Collidable c) {
        this.collidables.add(c);
    }
    /**
     * Assume an object moving from line.start() to line.end().
     * If this object will not collide with any of the collidables in this collection, return null.
     * Else, return the information about the closest collision that is going to occur.
     * @param trajectory is the trajectory of the object.
     * @return the information about the closest collision that is going to occur.
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        // Initialize the closest collision info to null and the closest distance to maximum value.
        CollisionInfo closest = null;
        double closestDistance = Double.MAX_VALUE;
        // Iterate through all collidables in the environment.
        for (int i = 0; i < collidables.size(); i++) {
            // Get the current collidable and its collision rectangle.
            Collidable c = collidables.get(i);
            Rectangle rect = c.getCollisionRectangle();
            // Check for intersection points between the trajectory and the rectangle.
            Point collisionPoint = trajectory.closestIntersectionToStartOfLine(rect);
            // If there is a collision point, calculate the distance from the start of the trajectory
            // to the collision point, and update the closest collision info if it's the closest one.
            if (collisionPoint != null) {
                double distance = trajectory.start().distance(collisionPoint);
                if (distance < closestDistance) {
                    closestDistance = distance;
                    closest = new CollisionInfo(collisionPoint, c);
                }
            }
        }
        // Return the closest collision info found, or null if no collision occurred.
        return closest;
    }
    /**
     * Remove the given collidable from the environment.
     * @param c the collidable to remove.
     */
    public void removeCollidable(Collidable c) {
        // Remove the collidable from the list of collidables.
        this.collidables.remove(c);
    }
}