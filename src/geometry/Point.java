package geometry;


/**
 * The Point class represents a point in 2D space.
 */
public class Point {

   private double x;
   private double y;

   private static final double EPSILON = 0.00001;

/**
 * Constructs a point with the given coordinates.
 * @param x the x coordinate.
 * @param y the y coordinate.
 */
   public Point(double x, double y) {
    this.x = x;
    this.y = y;
    }

/**
 * Returns the distance between this point and the other point.
 * @param other the other point.
 * @return the distance.
 */
   public double distance(Point other) {
    return Math.sqrt((this.x - other.getX()) * (this.x - other.getX())
                     + ((this.y - other.getY()) * (this.y - other.getY())));
    }

/**
 * Returns true if this point is equal to the other point.
 * @param other the other point.
 * @return true if equal, false otherwise.
 */
   public boolean equals(Point other) {
    return Math.abs(this.x - other.getX()) < EPSILON && Math.abs(this.y - other.getY()) < EPSILON;
   }

/**
 * Returns the x coordinate of this point.
 * @return the x coordinate.
 */
   public double getX() {
    return this.x;
    }

/**
 * Returns the y coordinate of this point.
 * @return the y coordinate.
 */
   public double getY() {
    return this.y;
    }
}