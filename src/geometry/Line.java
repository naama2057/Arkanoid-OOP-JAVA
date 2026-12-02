package geometry;

import java.util.List;

/**
 * The Line class represents a line segment between two points.
 */
public class Line {

   private Point start;
   private Point end;

   private static final double EPSILON = 0.00001;

/**
 * Constructs a line from two points.
 * @param start the start point.
 * @param end the end point.
 */
   public Line(Point start, Point end) {
    this.start = start;
    this.end = end;
    }

/**
 * Constructs a line from four coordinates.
 * @param x1 the x coordinate of the start point.
 * @param y1 the y coordinate of the start point.
 * @param x2 the x coordinate of the end point.
 * @param y2 the y coordinate of the end point.
 */
   public Line(double x1, double y1, double x2, double y2) {
    Point start = new Point(x1, y1);
    Point end = new Point(x2, y2);
    this.start = start;
    this.end = end;
    }

/**
 * Returns the length of the line.
 * @return the length.
 */
   public double length() {
    return this.start.distance(this.end);
    }

/**
 * Returns the middle point of the line.
 * @return the middle point.
 */
   public Point middle() {
    Point middle = new Point((this.start.getX() + this.end.getX()) / 2.0,
                             (this.start.getY() + this.end.getY()) / 2.0);
    return middle;
    }

/**
 * Returns the start point of the line.
 * @return the start point.
 */
   public Point start() {
    return this.start;
    }

/**
 * Returns the end point of the line.
 * @return the end point.
 */
   public Point end() {
    return this.end;
    }

/**
 * Returns the slope of the line.
 * @return the slope, or Double.MAX_VALUE if the line is vertical.
 */
public double slope() {
    if (Math.abs(this.start().getX() - this.end().getX()) < EPSILON) {
        return Double.MAX_VALUE;
    }
    return ((this.start().getY() - this.end().getY()) / (this.start().getX() - this.end().getX()));
}

/**
 * Returns true if this line intersects with the other line.
 * @param other the other line.
 * @return true if intersecting, false otherwise.
 */
   public boolean isIntersecting(Line other) {
    if (Math.abs(this.slope() - other.slope()) < EPSILON && !this.equals(other)) {
        return false;
    }
    if (this.intersectionWith(other) == null) {
        return false;
    }
    return true;
    }

/**
 * Returns true if this line intersects with both other lines.
 * @param other1 the first line.
 * @param other2 the second line.
 * @return true if intersecting with both, false otherwise.
 */
   public boolean isIntersecting(Line other1, Line other2) {
    return (this.isIntersecting(other1) && this.isIntersecting(other2));
    }

/**
 * Returns the intersection point of this line with the other line,
 * or null if they do not intersect.
 * @param other the other line.
 * @return the intersection point, or null.
 */
public Point intersectionWith(Line other) {
    double m1 = 0, b1 = 0, m2 = 0, b2 = 0, x = 0, y = 0;

    if (Math.abs(this.start().getX() - this.end().getX()) > EPSILON) {
        m1 = this.slope();
        b1 = this.start().getY() - m1 * this.start().getX();
    } else {
        b1 = this.start().getY();
    }

    if (Math.abs(other.start().getX() - other.end().getX()) > EPSILON) {
        m2 = other.slope();
        b2 = other.start().getY() - m2 * other.start().getX();
    } else {
        b2 = other.start().getY();
    }

    if (Math.abs(this.start().getX() - this.end().getX()) < EPSILON) {
        x = this.start().getX();
        y = m2 * x + b2;
    } else if (Math.abs(other.start().getX() - other.end().getX()) < EPSILON) {
        x = other.start().getX();
        y = m1 * x + b1;
    } else {
        x = (b2 - b1) / (m1 - m2);
        y = m1 * x + b1;
    }

    if (x >= Math.min(this.start().getX(), this.end().getX())
        && x <= Math.max(this.start().getX(), this.end().getX())
        && y >= Math.min(this.start().getY(), this.end().getY())
        && y <= Math.max(this.start().getY(), this.end().getY())
        && x >= Math.min(other.start().getX(), other.end().getX())
        && x <= Math.max(other.start().getX(), other.end().getX())
        && y >= Math.min(other.start().getY(), other.end().getY())
        && y <= Math.max(other.start().getY(), other.end().getY())) {
        return new Point(x, y);
    }
    return null;
}

/**
 * Returns the closest intersection point to the start of this line
 * with the given rectangle, or null if there are no intersections.
 * @param rect the rectangle.
 * @return the closest intersection point, or null.
 */
public Point closestIntersectionToStartOfLine(Rectangle rect) {
    List<Point> points = rect.intersectionPoints(this);

    if (points.isEmpty()) {
        return null;
    }

    Point closest = points.get(0);
    for (int i = 1; i < points.size(); i++) {
        if (points.get(i).distance(this.start) < closest.distance(this.start)) {
            closest = points.get(i);
        }
    }

    return closest;
}

/**
 * Returns true if this line is equal to the other line.
 * @param other the other line.
 * @return true if equal, false otherwise.
 */
   public boolean equals(Line other) {
    if (this.start.equals(other.start) && this.end.equals(other.end)
        || this.start.equals(other.end) && this.end.equals(other.start)) {
        return true;
    }
    return false;
    }

}