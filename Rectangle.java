/**
 * Rectangle class represents a rectangle in a 2D space.
 */
public class Rectangle {
    // The fields of the class.
    private Point upperLeft;
    private double width;
    private double height;
    /**
     * Constructor to create a rectangle.
     * @param upperLeft the upper left corner of the rectangle
     * @param width     the width of the rectangle
     * @param height    the height of the rectangle
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }
    /**
     * Return a (possibly empty) List of intersection points with the given line.
     * @param line is the line to check for intersection with.
     * @return a (possibly empty) List of intersection points with the specified line.
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        // Create a list to store intersection points.
        java.util.List<Point> intersectionPoints = new java.util.ArrayList<>();
        // Create lines representing the sides of the rectangle.
        Line topSide = new Line(upperLeft, new Point(upperLeft.getX() + width, upperLeft.getY()));
        Line bottomSide = new Line(new Point(upperLeft.getX(), upperLeft.getY() + height),
                new Point(upperLeft.getX() + width, upperLeft.getY() + height));
        Line leftSide = new Line(upperLeft, new Point(upperLeft.getX(), upperLeft.getY() + height));
        Line rightSide = new Line(new Point(upperLeft.getX() + width, upperLeft.getY()),
                new Point(upperLeft.getX() + width, upperLeft.getY() + height));
        // Check for intersections with each side
        addIntersectionIfExists(intersectionPoints, line.intersectionWith(topSide));
        addIntersectionIfExists(intersectionPoints, line.intersectionWith(bottomSide));
        addIntersectionIfExists(intersectionPoints, line.intersectionWith(leftSide));
        addIntersectionIfExists(intersectionPoints, line.intersectionWith(rightSide));
        // Return the list of intersection points.
        return intersectionPoints;
    }
    /**
     * Helper method to add intersection points to the list if they are not null.
     * @param intersectionPoints the list of intersection points
     * @param point the point to check and possibly add
     */
    private void addIntersectionIfExists(java.util.List<Point> intersectionPoints, Point point) {
        // Check if the point is not null, and if so, add it to the list.
        if (point != null) {
            intersectionPoints.add(point);
        }
    }
    /**
     * Get the upper left corner of the rectangle.
     * @return the upper left corner of the rectangle
     */
    public Point getUpperLeft() {
        return upperLeft;
    }
    /**
     * Get the width of the rectangle.
     * @return the width of the rectangle
     */
    public double getWidth() {
        return width;
    }
    /**
     * Get the height of the rectangle.
     * @return the height of the rectangle
     */
    public double getHeight() {
        return height;
    }
    /**
     * A method that creates an array of Lines representing the sides of the rectangle.
     * @return an array of Lines representing the sides of the rectangle.
     */
    public Line[] getSides() {
        // Create an array of Lines representing the sides of the rectangle.
        Line[] sides = new Line[4];
        // Create lines for each side of the rectangle.
        // Get the top side.
        sides[0] = new Line(upperLeft, new Point(upperLeft.getX() + width, upperLeft.getY()));
        // Get the bottom side.
        sides[1] = new Line(new Point(upperLeft.getX(), upperLeft.getY() + height),
                new Point(upperLeft.getX() + width, upperLeft.getY() + height));
        // Get the left side.
        sides[2] = new Line(upperLeft, new Point(upperLeft.getX(), upperLeft.getY() + height));
        // Get the right side.
        sides[3] = new Line(new Point(upperLeft.getX() + width, upperLeft.getY()),
                new Point(upperLeft.getX() + width, upperLeft.getY() + height));
        // Return the array of sides.
        return sides;
    }
    /**
     * A method that returns the top left corner of the rectangle as a Point object.
     * @return the top left corner of the rectangle as a Point object.
     */
    public Point getTopLeft() {
        // Return the upper left corner of the rectangle.
        return this.upperLeft;
    }
}
