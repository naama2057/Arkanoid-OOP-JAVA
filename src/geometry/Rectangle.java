package geometry;


import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import biuoop.DrawSurface;

/**
 * Class of rectangle.
 */
public class Rectangle {

    private Point topLeft;
    private Point bottomRight;

/**
 * Constructs a rectangle from two corner points.
 * @param topLeft the top-left corner.
 * @param bottomRight the bottom-right corner.
 */
    public Rectangle(Point topLeft, Point bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
    }

/**
 * Constructs a rectangle from the upper-left corner, width and height.
 * @param upperLeft the upper-left corner.
 * @param width the width of the rectangle.
 * @param height the height of the rectangle.
 */
    public Rectangle(Point upperLeft, double width, double height) {
        this.topLeft = upperLeft;
        this.bottomRight = new Point(upperLeft.getX() + width, upperLeft.getY() + height);
    }

/**
 * Returns the top-left corner of the rectangle.
 * @return the top-left point.
 */
    public Point getX1() {
        return this.topLeft;
    }

/**
 * Returns the top-right corner of the rectangle.
 * @return the top-right point.
 */
    public Point getX2() {
        return new Point(this.bottomRight.getX(), this.topLeft.getY());
    }

/**
 * Returns the bottom-left corner of the rectangle.
 * @return the bottom-left point.
 */
    public Point getX3() {
        return new Point(this.topLeft.getX(), this.bottomRight.getY());

    }

/**
 * Returns the bottom-right corner of the rectangle.
 * @return the bottom-right point.
 */
    public Point getX4() {
        return this.bottomRight;
    }


/**
 * Returns the upper-left corner of the rectangle.
 * @return the upper-left point.
 */
        public Point getUpperLeft() {
        return this.topLeft;
    }

/**
 * Returns the width of the rectangle.
 * @return the width.
 */
    public double getWidth() {
        return this.bottomRight.getX() - this.topLeft.getX();
    }

/**
 * Returns the height of the rectangle.
 * @return the height.
 */
    public double getHeight() {
        return this.bottomRight.getY() - this.topLeft.getY();
    }

/**
 * Returns the top edge of the rectangle as a line.
 * @return the top edge.
 */
    public Line getTopEdge() {
        return new Line(this.topLeft, this.getX2());
    }

/**
 * Returns the bottom edge of the rectangle as a line.
 * @return the bottom edge.
 */
    public Line getBottomEdge() {
        return new Line(this.getX3(), this.bottomRight);
    }

/**
 * Returns the left edge of the rectangle as a line.
 * @return the left edge.
 */
    public Line getLeftEdge() {
        return new Line(this.topLeft, this.getX3());
    }

/**
 * Returns the right edge of the rectangle as a line.
 * @return the right edge.
 */
    public Line getRightEdge() {
        return new Line(this.getX2(), this.bottomRight);
    }

/**
* Return a (possibly empty) list of intersection points with the specified line.
* @param line the line to check intersections with.
* @return list of intersection points.
*/
    public List<Point> intersectionPoints(Line line) {
        List<Point> points = new ArrayList<Point>();

        Point top = line.intersectionWith(this.getTopEdge());
        Point bottom = line.intersectionWith(this.getBottomEdge());
        Point left = line.intersectionWith(this.getLeftEdge());
        Point right = line.intersectionWith(this.getRightEdge());

        if (top != null) {
            points.add(top);
        }
        if (bottom != null) {
            points.add(bottom);
        }
        if (left != null) {
            points.add(left);
        }
        if (right != null) {
            points.add(right);
        }

        return points;
    }


/**
 * Draws the rectangle on the given DrawSurface with the given color.
 * @param surface the draw surface.
 * @param color the color to fill with.
 */
   public void drawOn(DrawSurface surface, Color color) {
    surface.setColor(color);
    surface.fillRectangle((int) this.topLeft.getX(), (int) this.topLeft.getY(),
    (int) (this.bottomRight.getX() - this.topLeft.getX()), (int) (this.bottomRight.getY() - this.topLeft.getY()));
   }


/**
 * Returns true if a ball with the given center and radius overlaps with this rectangle.
 * @param x the x coordinate of the ball's center.
 * @param y the y coordinate of the ball's center.
 * @param radius the radius of the ball.
 * @return true if the ball is inside or overlaps the rectangle, false otherwise.
 */
   public boolean isInside(double x, double y, int radius) {
        return x + radius > this.topLeft.getX()
        && x - radius < this.bottomRight.getX()
        && y + radius > this.topLeft.getY()
        && y - radius < this.bottomRight.getY();
    }

}

