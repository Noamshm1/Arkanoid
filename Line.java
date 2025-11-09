/**
 * A class that represents a line.
 */
public class Line {
    // Define a constant for the double comparison.
    static final double COMPARISON_THRESHOLD = 0.00001;
    // The fields of the class - two points that define the line segment
    private Point start;
    private Point end;
    /**
     * The first constructor of the class - turns two points into a line.
     * @param start is the start point of the line.
     * @param end   is the end point of the line.
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    /**
     * The second constructor of the class - turns four doubles into a line.
     * @param x1 is the x coordinate of the start point.
     * @param y1 is the y coordinate of the start point.
     * @param x2 is the x coordinate of the end point.
     * @param y2 is the y coordinate of the end point.
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }
    /**
     * A method that calculates and returns the length of this line.
     * @return the length of the line.
     */
    public double length() {
        return start.distance(end());
    }
    /**
     * A method that returns the middle point of the line.
     * @return the middle point of the line.
     */
    public Point middle() {
        // Calculate the middle point of the line using the formula for the middle point.
        Point middlePoint = new Point((start.getX() + end().getX()) / 2, (start.getY() + end().getY()) / 2);
        // Return the middle point.
        return middlePoint;
    }
    /**
     * A method that returns the start point of the line.
     * @return the start point of the line.
     */
    public Point start() {
        return start;
    }
    /**
     * A method that returns the end point of the line.
     * @return the end point of the line.
     */
    public Point end() {
        return end;
    }
    /**
     * A method that returns the slope of a given line.
     //* @param line is the line.
     * @return the slope of the line.
     */
    public double slope() {
        // If the line is vertical, the slope is infinity (I decided to define it this way in order to avoid
        // dividing by zero - edge case).
        if (doubleEquals(this.end().getX(), this.start.getX())) {
            return Double.POSITIVE_INFINITY;
        }
        // Otherwise, the slope is calculated according to the well-known formula.
        return (this.end().getY() - this.start.getY()) / (this.end().getX() - this.start.getX());
    }
    /**
     * A method that returns true if the lines intersect, false otherwise.
     * @param other is the other line.
     * @return true if the lines intersect, false otherwise.
     */
    public boolean isIntersecting(Line other) {
        // If the one or both of the lines are points, they intersect only in a few particular cases.
        // If both of the lines are points, they intersect only if they are the same point.
        if (this.start.equals(this.end()) && other.start.equals(other.end())) {
            if (doubleEquals(this.start.getX(), other.start.getX())) {
                return true;
            }
            return false;
        } else if (this.start.equals(this.end())) {
            if (other.onSegment(this.start)) {
                return true;
            }
            return false;
        } else if (other.start.equals(other.end())) {
            if (this.onSegment(other.start)) {
                return true;
            }
            return false;
        }
        // If the lines are equal or include each other, they intersect.
        if (equals(other) || isInclusion(other)) {
            return true;
        }
        // Calculate the slopes.
        double slope1 = slope();
        double slope2 = other.slope();
        // Creating variables to store the intersection point.
        double x = 0;
        double y = 0;
        // If the slopes are the same, the lines could only intersect if the start or end point are equal,
        // because the lines are not equal or include each other. Otherwise, return false.
        if (doubleEquals(slope1, slope2)) {
            // Check if the lines intersect at the start or end point only.
            if ((this.start.equals(other.start))
                || (this.start.equals(other.end()))
                || (this.end().equals(other.start))
                || (this.end().equals(other.end()))) {
                return true;
            }
            return false;
        }
        // The slopes are different. We will calculate the intersection point.
        // If both of the lines are vertical, they will intersect only if the start or end point of one line are equal
        // to the start or end point of the other line.
        if (doubleEquals(this.start().getX(), this.end().getX())
                && doubleEquals(other.start().getX(), other.end().getX())) {
            if (doubleEquals(this.start().getY(), other.start().getY())
                    || doubleEquals(this.start().getY(), other.end().getY())
                    || doubleEquals(this.end().getY(), other.start().getY())
                    || doubleEquals(this.end().getY(), other.end().getY())) {
                return true;
            }
            return false;
        }
        // If one of the lines is vertical, we will calculate the intersection point accordingly.
        if (doubleEquals(this.start.getX(), this.end().getX())
                || doubleEquals(other.start.getX(), other.end().getX())) {
            // If the first line is vertical, we will calculate the intersection point accordingly.
            if (doubleEquals(this.start.getX(), this.end().getX())) {
                x = start.getX();
                y = other.slope() * (x - other.start.getX()) + other.start.getY();
            }
            // If the second line is vertical, we will calculate the intersection point accordingly.
            if (doubleEquals(other.start.getX(), other.end().getX())) {
                x = other.start.getX();
                y = this.slope() * (x - start.getX()) + start.getY();
            }
        } else {
            // Otherwise, both of the lines are not vertical, and we will calculate the intersection point according
            // to the formula I developed from the equations of the lines.
            double yIntercept1 = this.yIntercept();
            double yIntercept2 = other.yIntercept();
            x = (yIntercept2 - yIntercept1) / (slope1 - slope2);
            y = slope1 * x + yIntercept1;
        }
        // If the intersection point is on both lines, the lines intersect, otherwise they don't.
        return this.onSegment(new Point(x, y)) && other.onSegment(new Point(x, y));
    }
    /** A method that checks if a given point is on a given line segment.
     * @param point is the point.
     * @return true if the point is on the line segment, false otherwise. */
    public boolean onSegment(Point point) {
        // Check if the point is on the line segment by checking if the sum of the distances from the start to the
        // point and from the point to the end equals to the distance from the start to the end.
        double distStartToP = this.start.distance(point);
        double distPToEnd = point.distance(this.end);
        double distStartToEnd = this.start.distance(this.end);
        // Return true if the distance from the start point to the point plus the distance from the point to the end.
        return doubleEquals(distStartToEnd, distStartToP + distPToEnd);
    }
    /**
     * A method that returns true if two lines intersect with this line, false otherwise.
     * @param other1 is the first other line.
     * @param other2 is the second other line.
     * @return true if two lines intersect with this line, false otherwise.
     */
    public boolean isIntersecting(Line other1, Line other2) {
        // Check if both lines intersect with this line, and return true if they do.
        return isIntersecting(other1) && isIntersecting(other2);
    }
    /**
     * A method that returns true if the lines are include one another, false otherwise.
     * @param other is the other line.
     * @return true if the lines are inclusive, false otherwise.
     */
    public boolean isInclusion(Line other) {
        // If the lines are equal, they have infinite intersection points - which means inclusion.
        if (equals(other)) {
            return true;
        }
        // If one of the lines is a point, it can only be included in the other line if it is on the line segment.
        if (this.start.equals(this.end()) && other.start.equals(other.end())) {
            return this.start.equals(other.start);
        } else if (this.start.equals(this.end())) {
            return other.onSegment(this.start);
        } else if (other.start.equals(other.end())) {
            return this.onSegment(other.start);
        }
        // Calculate the slopes of the lines.
        double slope1 = slope();
        double slope2 = other.slope();
        /* If the lines have the same slope, they include each other only if the start or end point of one line are
           on the other line, but not on the edges. */
        if ((doubleEquals(slope1, slope2) && doubleEquals(this.yIntercept(), other.yIntercept()))
                && ((other.start().getX() < this.start().getX()  && this.start().getX() < other.end().getX())
                || (other.start().getX() < this.end().getX() && this.end().getX() < other.end().getX())
                || (this.start().getX() < other.start().getX() && other.start().getX() < this.end().getX())
                || (this.start().getX() < other.end().getX() && other.end().getX() < this.end().getX()))) {
                return true;
        }
        /* If one of the lines is vertical, he doesn't have a slope. It can only be included in the other line if
        the other line is vertical too, and the start or end points are on the other line.*/
        if (doubleEquals(this.start().getX(), this.end().getX())
                && doubleEquals(other.start().getX(), other.end().getX())
                && doubleEquals(this.start().getX(), other.start().getX())) {
            if ((other.start().getY() < this.start().getY() && this.start().getY() < other.end().getY())
                    || (other.start().getY() < this.end().getY() && this.end().getY() < other.end().getY())
                    || (this.start().getY() < other.start().getY() && other.start().getY() < this.end().getY())
                    || (this.start().getY() < other.end().getY() && other.end().getY() < this.end().getY())) {
                return true;
            }
        }
        return false;
    }
    /**
     * A method that returns the y-intercept of a given line segment.
     * @return the y-intercept of the line.
     */
    public double yIntercept() {
        // If the line is vertical, return infinity.
        if (doubleEquals(this.start.getX(), this.end().getX())) {
            return Double.POSITIVE_INFINITY;
        }
        // Otherwise, Calculate the y intercept of the line, using the formula for a line.
        double slope = this.slope();
        return this.start.getY() + slope * (-1) * (this.start.getX());
    }
    /** A method that returns the intersection point of two lines if they intersect, null otherwise.
     * @param other is the other line.
     * @return the intersection point of the two lines. */
    public Point intersectionWith(Line other) {
        // Handle the case of the lines being points.
        if (this.start.equals(this.end()) && other.start.equals(other.end())) {
            if (this.start.equals(other.start)) {
                return this.start;
            }
            return null;
        }
        // Handle the case of one of the lines being a point.
        if (this.start.equals(this.end())) {
            if (other.onSegment(this.start)) {
                return this.start;
            }
            return null;
        }
        // Handle the case of the other line being a point.
        if (other.start.equals(other.end())) {
            if (this.onSegment(other.start)) {
                return other.start;
            }
            return null;
        }
        // If the lines are equal,or if the lines don't intersect, return null.
        if (this.equals(other) || !(this.isIntersecting(other)) || this.isInclusion(other)) {
            return null;
        }
        // If one of the lines is vertical, we will calculate the intersection point accordingly.
        if (doubleEquals(start.getX(), end().getX()) || doubleEquals(other.start.getX(), other.end().getX())) {
            // If the first line is vertical, we will calculate the intersection point accordingly.
            if (doubleEquals(start.getX(), end().getX())) {
                double x = start.getX();
                double y = other.slope() * (x - other.start.getX()) + other.start.getY();
                return new Point(x, y);
            }
            // If the second line is vertical, we will calculate the intersection point accordingly.
            if (doubleEquals(other.start.getX(), other.end().getX())) {
                double x = other.start.getX();
                double y = this.slope() * (x - start.getX()) + start.getY();
                return new Point(x, y);
            }
        }
        // Otherwise, both of the lines are not vertical, and we will calculate the intersection point according to a
        // the formula I developed from the equations of the lines.
        double slope1 = this.slope();
        double slope2 = other.slope();
        // If the slopes are the same, the lines could only intersect if the start or end point are equal.
        if (doubleEquals(slope1, slope2)) {
            // Check if the lines intersect at the start or end point only.
            if ((this.start().equals(other.start()))
                || (this.start().equals(other.end()))) {
                return this.start();
            }
                if ((this.end().equals(other.start()))
                || (this.end().equals(other.end()))) {
                return this.end();
            }
            return null;
        }
        // If the slopes are different we will calculate the intersection normally.
        double yIntercept1 = this.yIntercept();
        double yIntercept2 = other.yIntercept();
        double x = (yIntercept2 - yIntercept1) / (slope1 - slope2);
        double y = slope1 * x + yIntercept1;
        return new Point(x, y);
    }
    /** A method that returns true if the lines are equal (look the same), false otherwise.
     * @param other is the other line.
     * @return true if the lines are equal (look the same), false otherwise. */
    public boolean equals(Line other) {
        return (start.equals(other.start) && end().equals(other.end()))
                || (start.equals(other.end()) && end().equals(other.start));
    }
    /**
     * If this line does not intersect with the rectangle, return null.
     * Otherwise, return the closest intersection point to the start of the line.
     * @param rectangle is the rectangle.
     * @return the closest intersection point to the start of the line.
     */
    public Point closestIntersectionToStartOfLine(Rectangle rectangle) {
        // Get the intersection points of the line with the rectangle.
        java.util.List<Point> intersectionPoints = rectangle.intersectionPoints(this);
        // If there are no intersection points, return null.
        if (intersectionPoints.isEmpty()) {
            return null;
        }
        // Find the closest intersection point to the start of the line.
        Point closestPoint = intersectionPoints.get(0);
        double minDistance = this.start.distance(closestPoint);
        // Iterate through the intersection points to find the closest one.
        for (int i = 0; i < intersectionPoints.size(); i++) {
            double distance = this.start.distance(intersectionPoints.get(i));
            // Check if the distance is less than the minimum distance.
            if (distance < minDistance) {
                closestPoint = intersectionPoints.get(i);
                minDistance = distance;
            }
        }
        // Return the closest intersection point.
        return closestPoint;
    }
    /**
     * A method that returns if two doubles are equal.
     * @param a is the first double.
     * @param b is the second double.
     * @return true if the two doubles are equal, false otherwise.
     */
    public static boolean doubleEquals(double a, double b) {
        return Math.abs(a - b) < COMPARISON_THRESHOLD;
    }
    /**
     * A method that returns the distance from a given point to the Line., using a formula I
     * developed from the dot product.
     * @param point is the point to which the distance is calculated.
     * @return the distance from the point to the line.
     */
    public double distanceToPoint(Point point) {
        // Get the coordinates of the start and end points of the line.
        double x1 = this.start().getX();
        double y1 = this.start().getY();
        double x2 = this.end().getX();
        double y2 = this.end().getY();
        // Calculate line length squared.
        double lineLengthSquared = Math.pow(this.length(), 2);
        // If line is a point, we simply calculate distance to that point.
        if (lineLengthSquared == 0) {
            return this.length();
        }
        /* Calculate the projection of the point on the line. This gives us a number that indicates
        where the projection falls on the line segment.
        This formula is based on the dot product, and I found it on the internet.
         */
        double whereProjectionFalls = ((point.getX() - x1) * (x2 - x1)
                + (point.getY() - y1) * (y2 - y1)) / lineLengthSquared;
        // Make the parameter be within the range [0, 1] to ensure we get a point on the line.
        whereProjectionFalls = Math.max(0, Math.min(1, whereProjectionFalls));
        // Calculate the closest point on the line according to where the projection falls.
        double closestX = x1 + whereProjectionFalls * (x2 - x1);
        double closestY = y1 + whereProjectionFalls * (y2 - y1);
        // Return the distance to the closest point we calculated before.
        return point.distance(new Point(closestX, closestY));
    }
    /**
     * A method that checks if a line is vertical.
     * @return true if the line is vertical, false otherwise.
     */
    public boolean isLineVertical() {
        // Check if the line is vertical by comparing the x coordinates of the start and end points.
        return doubleEquals(this.start.getX(), this.end().getX());
    }
    /**
     * A method that returns the distance from this line segment to another line segment.
     * @param other is the other line segment.
     * @return the distance from this line segment to the other line segment.
     */
    public double distanceToLine(Line other) {
        // Get the shortest distance from this line to the start or end point of the other line.
        return Math.min(this.distanceToPoint(other.start()), this.distanceToPoint(other.end()));
    }
}