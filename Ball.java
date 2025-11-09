import biuoop.DrawSurface;

import java.util.ArrayList;
import java.util.List;

/**
 * The Ball class represents a ball in a 2D space.
 * It has fields of a center point, a radius, and a color.
 */
public class Ball implements Sprite {
    // The fields of the class.
    private Point center;
    private int radius;
    private java.awt.Color color;
    private Velocity velocity;
    private GameEnvironment gameEnvironment;
    private List<HitListener> hitListeners = new ArrayList<HitListener>();
    /**
     * The constructor of the class.
     *
     * @param center is the center of the ball.
     * @param radius is the radius of the ball.
     * @param color  is the color of the ball.
     */
    public Ball(Point center, int radius, java.awt.Color color) {
        this.center = center;
        this.radius = radius;
        this.color = color;
    }
    /**
     * The constructor of the class.
     *
     * @param x      is the x coordinate of the center of the ball.
     * @param y      is the y coordinate of the center of the ball.
     * @param radius is the radius of the ball.
     * @param color  is the color of the ball.
     */
    public Ball(double x, double y, int radius, java.awt.Color color) {
        this.center = new Point(x, y);
        this.radius = radius;
        this.color = color;
    }
    /**
     * A method that returns the x coordinate of the center of the ball.
     *
     * @return the x coordinate of the center of the ball.
     */
    public double getX() {
        return center.getX();
    }
    /**
     * A method that returns the y coordinate of the center of the ball.
     *
     * @return the y coordinate of the center of the ball.
     */
    public double getY() {
        return center.getY();
    }
    /**
     * A method that returns the radius of the ball.
     *
     * @return the radius of the ball.
     */
    public int getSize() {
        return radius;
    }
    /**
     * A method that returns the color of the ball.
     *
     * @return the color of the ball.
     */
    public java.awt.Color getColor() {
        return color;
    }
    /**
     * A method that draws the ball on the given drawSurface.
     *
     * @param surface is the draw surface.
     */
    public void drawOn(DrawSurface surface) {
        // Set the color of the ball.
        surface.setColor(getColor());
        // Draw the ball.
        surface.fillCircle((int) center.getX(), (int) center.getY(), radius);
    }
    /**
     * A method that sets the velocity of the ball.
     *
     * @param v is the velocity of the ball.
     */
    public void setVelocity(Velocity v) {
        // Set the velocity of the ball.
        this.velocity = v;
    }
    /**
     * A method that moves the ball one step.
     */
    public void moveOneStep() {
        // Create possible collision trajectories from four edge points of the ball,
        // in order to handle the collision correctly.
        Point[] edgePoints = new Point[]{
                new Point(center.getX() + radius, center.getY()),     // right edge
                new Point(center.getX() - radius, center.getY()),     // left edge
                new Point(center.getX(), center.getY() + radius),     // bottom edge
                new Point(center.getX(), center.getY() - radius),      // top edge
                new Point(center.getX() + radius * Math.sqrt(2) / 2, center.getY() - radius * Math.sqrt(2) / 2),
                new Point(center.getX() - radius * Math.sqrt(2) / 2, center.getY() - radius * Math.sqrt(2) / 2),
                new Point(center.getX() + radius * Math.sqrt(2) / 2, center.getY() + radius * Math.sqrt(2) / 2),
                new Point(center.getX() - radius * Math.sqrt(2) / 2, center.getY() + radius * Math.sqrt(2) / 2)
        };
        // Check for possible collisions with the game environment.
        // Initialize the closest collision to null and the closest distance to maximum value.
        CollisionInfo closestCollision = null;
        double closestDistance = Double.MAX_VALUE;
        // Check each edge point for possible collision.
        for (int i = 0; i < edgePoints.length; i++) {
            // Create a trajectory from the edge point to the new position of the ball.
            Point edgeStart = edgePoints[i];
            Point edgeEnd = velocity.applyToPoint(edgeStart);
            Line edgeTrajectory = new Line(edgeStart, edgeEnd);
            // Check for collision with the game environment.
            CollisionInfo info = gameEnvironment.getClosestCollision(edgeTrajectory);
            // If there is a collision, check if it is the closest one, and update the closest collision and distance.
            if (info != null) {
                double dist = edgeStart.distance(info.collisionPoint());
                if (dist < closestDistance) {
                    closestDistance = dist;
                    closestCollision = info;
                }
            }
        }
        // If there is a collision, handle it.
        if (closestCollision != null) {
            // Get the collision point and object.
            Point collisionPoint = closestCollision.collisionPoint();
            Collidable obj = closestCollision.collisionObject();
            // Calculate the new velocity after the collision.
            this.setVelocity(obj.hit(this, collisionPoint, this.velocity));
            // Moves the ball to the outside of the block if it is colliding with it.
            this.handleCollision(obj.getCollisionRectangle(), collisionPoint);
        } else {
            // No collision - move normally to the end of the trajectory.
            this.center = this.velocity.applyToPoint(this.center);
        }
    }
    /**
     * A method that gets the center of the ball.
     *
     * @return the center of the ball.
     */
    public Point getCenter() {
        // Return the center of the ball.
        return this.center;
    }
    /**
     * A method that sets the game environment of the ball.
     *
     * @param gameEnvironment is the game environment of the ball.
     */
    public void setGameEnvironment(GameEnvironment gameEnvironment) {
        // Set the game environment of the ball.
        this.gameEnvironment = gameEnvironment;
    }
    /**
     * A method that notifies the ball that time has passed.
     * For the ball, this means moving it one step.
     */
    public void timePassed() {
        // Move the ball one step.
        this.moveOneStep();
    }
    /**
     * A method that adds the ball to the game.
     *
     * @param g is the game to add the ball to.
     */
    public void addToGame(Game g) {
        // Add the ball to the game.
        g.addSprite(this);
    }
    /**
     * A method thar solves the problem of a ball getting stuck in a rectangle.
     * Actually, It is made this way because of the ball getting stuck in the paddle.
     * It moves the ball to the outside of the paddle.
     * @param rect           is the rectangle that the ball is colliding with.
     * @param collisionPoint is the point of collision.
     */
    public void handleCollision(Rectangle rect, Point collisionPoint) {
        // Get the radius of the ball and the coordinates of the collision point.
        double radius = this.getSize();
        double x = collisionPoint.getX();
        double y = collisionPoint.getY();
        // Get the coordinates of the rectangle.
        double left = rect.getUpperLeft().getX();
        double right = left + rect.getWidth();
        double top = rect.getUpperLeft().getY();
        double bottom = top + rect.getHeight();
        // Initialize the new coordinates of the center of the ball.
        double newX = this.center.getX();
        double newY = this.center.getY();
        double epsilon = 0.001;
        // Check if the ball is colliding with the rectangle and move it outside of it.
        if (Math.abs(x - left) < epsilon) {
            newX = left - radius - epsilon;
        } else if (Math.abs(x - right) < epsilon) {
            newX = right + radius + epsilon;
        } else if (Math.abs(y - top) < epsilon) {
            newY = top - radius - epsilon;
        } else if (Math.abs(y - bottom) < epsilon) {
            newY = bottom + radius + epsilon;
        }
        // Update the center of the ball with the new coordinates.
        this.center = new Point(newX, newY);
    }
    /**
     * A method that sets the velocity of the velocity.
     *
     * @param dx is the new velocity of the velocity.
     * @param dy is the new velocity of the velocity.
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }
    /**
     * A method that returns the velocity of the ball.
     *
     * @return the velocity of the velocity.
     */
    public Velocity getVelocity() {
        return this.velocity;
    }
    /**
     * A method that sets the color of the ball.
     *
     * @param color is the new color of the ball.
     */
    public void setColor(java.awt.Color color) {
        this.color = color;
    }
    /**
     * A method that sets the center of the ball.
     *
     * @param center is the new center of the ball.
     */
    public void setCenter(Point center) {
        this.center = center;
    }
    /**
     * A method that adds a hit listener to the ball.
     *
     * @param hl is the hit listener to add.
     */
    public void addHitListener(HitListener hl) {
        // Add the hit listener to the list of hit listeners.
        this.hitListeners.add(hl);
    }
    /**
     * A method that removes a hit listener from the ball.
     *
     * @param hl is the hit listener to remove.
     */
    public void removeHitListener(HitListener hl) {
        // Remove the hit listener from the list of hit listeners.
        this.hitListeners.remove(hl);
    }
}