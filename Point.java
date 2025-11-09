/**
 * A class that represents a point.
 * */
public class Point {

    // Define a constant for the double comparison.
    public static final double COMPARISON_THRESHOLD = 0.00001;
    // The fields of the class - the x and y coordinates
    private double x;
    private double y;

    /** The constructor of the class.
     * @param x is the x coordinate of the point.
     * @param y is the y coordinate of the point. */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /** A method that calculates and returns the distance of this point to the other point.
     * @param other is the other point.
     * @return the distance between the two points. */
    public double distance(Point other) {
        return Math.sqrt((this.getX() - other.getX()) * (this.getX() - other.getX())
                + (this.getY() - other.getY()) * (this.getY() - other.getY()));
    }

    /** A method that returns true is the points are equal, false otherwise.
     * @param other is the other point.
     * @return true if the points are equal, false otherwise.
     */
    public boolean equals(Point other) {
        return doubleEquals(other.getX(), this.getX()) && doubleEquals(this.getY(), other.getY());
    }

    /** A method that returns the x value of the point.
     * @return the x coordinate of the point. */
    public double getX() {
        return x;
    }
    /** A method that returns the y value of the point.
     * @return the y coordinate of the point. */
    public double getY() {
        return y;
    }

    /**
     * A method that returns if two doubles are equal.
     * @param a is the first double.
     * @param b is the second double.
     * @return true if the two doubles are equal, false otherwise.
     */
    public static boolean doubleEquals(double a, double b) {
        return Math.abs(a - b) < Point.COMPARISON_THRESHOLD;
    }
}
