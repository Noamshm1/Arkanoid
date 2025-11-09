/**
 * This class represents a velocity vector in 2D space.
 * It has two fields: dx and dy, which represent the change in x and y coordinates.
 */
public class Velocity {
    // The fields of the class are dx and dy.
    private double dx;
    private double dy;
    /**
     * The constructor of the class.
     * @param dx is the change in x coordinate.
     * @param dy is the change in y coordinate.
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }
    /**
     * A method that returns the change in x coordinate.
     * @return the change in x coordinate.
     */
    public double getDx() {
        return dx;
    }
    /**
     * A method that returns the change in y coordinate.
     * @return the change in y coordinate.
     */
    public double getDy() {
        return dy;
    }
    /**
     * A method that takes a point and returns a new point that is the result of adding the velocity to the point.
     * @param p is the point to which the velocity is added.
     * @return a new point that is the result of adding the velocity to the point.
     */
    public Point applyToPoint(Point p) {
        double x = this.dx + p.getX();
        double y = this.dy + p.getY();
        return new Point(x, y);
    }
    /**
     * A method that constructs a velocity from an angle and a speed, where 0 angle is straight up.
     * @param angle is the angle of the velocity in degrees.
     * @param speed is the speed of the velocity.
     * @return a new velocity that is the result of the angle and speed.
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        // Convert angle to radians.
        double angleInRadians = Math.toRadians(angle);
        // Get the dx and dy components of the velocity.
        double dx = Math.sin(angleInRadians);
        double dy = -Math.cos(angleInRadians);
        // Normalize the vector to unit length
        double normalizer = Math.sqrt(dx * dx + dy * dy);
        dx = dx / normalizer;
        dy = dy / normalizer;
        // Scale to the desired speed.
        dx *= speed;
        dy *= speed;
        // Return the new velocity.
        return new Velocity(dx, dy);
    }
    /**
     * A method that returns the speed of the velocity, as the length of the vector.
     * @return the speed of the velocity.
     */
    public double getSpeed() {
        return Math.sqrt(this.dx * this.dx + this.dy * this.dy);
    }
    /**
     * A method that sets the dx of the velocity.
     * @param dx is the new dx of the velocity.
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    /**
     * A method that sets the dy of the velocity.
     * @param dy is the new dy of the velocity.
     */
    public void setDy(double dy) {
        this.dy = dy;
    }
}
