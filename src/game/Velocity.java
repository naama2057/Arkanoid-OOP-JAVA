package game;
import geometry.Point;

/**
 * Velocity specifies the change in position on the `x` and the `y` axes.
 */
public class Velocity {

    private double dx;
    private double dy;

/**
 * Constructor.
 * @param dx the change in position on the x axis.
 * @param dy the change in position on the y axis.
 */
   public Velocity(double dx, double dy) {
    this.dx = dx;
    this.dy = dy;
   }

/**
 * Creates a velocity from an angle and speed.
 * @param angle the angle in degrees.
 * @param speed the speed.
 * @return a new velocity with the given angle and speed.
 */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double radians = Math.toRadians(angle);
        double dx = speed * Math.sin(radians);
        double dy = -speed * Math.cos(radians);
        return new Velocity(dx, dy);
   }

/**
 * Returns the change in position on the x axis.
 * @return dx.
 */
   public double getDx() {
    return this.dx;
   }

/**
 * Returns the change in position on the y axis.
 * @return dy.
 */
   public double getDy() {
    return this.dy;
   }

/**
 * Applies the velocity to a point and returns the new point.
 * @param p the original point.
 * @return the new point after applying the velocity.
 */
   public Point applyToPoint(Point p) {
    return new Point(p.getX() + this.dx, p.getY() + dy);
   }
}
