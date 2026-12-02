package sprites;

import java.awt.Color;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import collision.Collidable;
import game.Game;
import game.Velocity;
import geometry.Point;
import geometry.Rectangle;

/**
 * Represents the paddle in the game, controlled by the keyboard.
 * The paddle can move left and right and bounces balls at different angles
 * depending on where they hit.
 */
public class Paddle implements Sprite, Collidable {

   private biuoop.KeyboardSensor keyboard;
   private Rectangle rect;
   private java.awt.Color color;
   private int speed;

   private static final int ACUTE_ANGLE = 30;
   private static final int SIXTY_ANGLE = 60;
   private static final int CIRCLE_ANGLE = 360;
   private static final int MAX_X = 800;
   private static final int MAX_Y = 600;
   private static final int WIDTH = 10;
   private static final double EPSILON = 0.00001;

/**
 * Constructs a paddle with the given keyboard, rectangle, color and speed.
 * @param keyboard the keyboard sensor.
 * @param rect the rectangle representing the paddle.
 * @param color the color of the paddle.
 * @param speed the movement speed of the paddle.
 */
   public Paddle(biuoop.KeyboardSensor keyboard, Rectangle rect, Color color, int speed) {
    this.keyboard = keyboard;
    this.rect = rect;
    this.color = color;
    this.speed = speed;
   }

/**
 * Moves the paddle horizontally by the given amount.
 * @param dx the amount to move.
 */
    private void movePaddle(double dx) {
        double newX = this.rect.getUpperLeft().getX() + dx;
        if (newX < WIDTH) {
            newX = newX + (MAX_X - 2 * WIDTH);
        }
        if (newX + this.rect.getWidth() > MAX_X - WIDTH) {
            newX = newX - (MAX_X - 2 * WIDTH);
        }
        this.rect = new Rectangle(new Point(newX, this.rect.getUpperLeft().getY()),
                           this.rect.getWidth(), this.rect.getHeight());
    }

/**
 * Moves the paddle left.
 */
    public void moveLeft() {
        movePaddle(-this.speed);
    }

/**
 * Moves the paddle right.
 */
    public void moveRight() {
        movePaddle(this.speed);
    }

/**
 * Moves the paddle according to the key pressed.
 */
   public void timePassed() {
    if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
        this.moveLeft();
    }
    if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
        this.moveRight();
    }
}

/**
 * Draws the paddle on the given DrawSurface, including any wrapped part.
 * @param d the draw surface.
 */
   public void drawOn(DrawSurface d) {
    this.rect.drawOn(d, this.color);

    if (this.rect.getUpperLeft().getX() + this.rect.getWidth() > MAX_X - 10) {
        double overflowWidth = this.rect.getUpperLeft().getX() + this.rect.getWidth() - (MAX_X - 10);
        Rectangle leftPart = new Rectangle(new Point(10, this.rect.getUpperLeft().getY()),
                                           overflowWidth, this.rect.getHeight());
        leftPart.drawOn(d, this.color);
    }

    if (this.rect.getUpperLeft().getX() < 10) {
        double overflowWidth = 10 - this.rect.getUpperLeft().getX();
        Rectangle rightPart = new Rectangle(new Point(MAX_X - 10 - overflowWidth,
                                            this.rect.getUpperLeft().getY()),
                                            overflowWidth, this.rect.getHeight());
        rightPart.drawOn(d, this.color);
    }
}

/**
 * Get the collision rectangle of the paddle.
 * @return rectangle.
 */
   public Rectangle getCollisionRectangle() {
    return this.rect;
}

/**
 * Notify the paddle that a collision occurred and return the new velocity.
 * @param hitter the ball that hit the paddle.
 * @param collisionPoint the point of collision.
 * @param currentVelocity the current velocity.
 * @return the new velocity after the hit.
 */
public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
    double topY = this.rect.getUpperLeft().getY();
    double bottomY = topY + this.rect.getHeight();
    double leftX = this.rect.getUpperLeft().getX();
    double rightX = leftX + this.rect.getWidth();

    if (Math.abs(collisionPoint.getX() - leftX) < EPSILON
        || Math.abs(collisionPoint.getX() - rightX) < EPSILON) {
        return new Velocity(-currentVelocity.getDx(), currentVelocity.getDy());
    }

    if (Math.abs(collisionPoint.getY() - bottomY) < EPSILON) {
        return new Velocity(currentVelocity.getDx(), Math.abs(currentVelocity.getDy()));
    }

    double regionWidth = this.rect.getWidth() / 5;
    double hitX = collisionPoint.getX();

    if (hitX < leftX + regionWidth) {
        return Velocity.fromAngleAndSpeed(
            CIRCLE_ANGLE - SIXTY_ANGLE, Math.hypot(currentVelocity.getDx(), currentVelocity.getDy()));
    } else if (hitX < leftX + 2 * regionWidth) {
        return Velocity.fromAngleAndSpeed(
            CIRCLE_ANGLE - ACUTE_ANGLE, Math.hypot(currentVelocity.getDx(), currentVelocity.getDy()));
    } else if (hitX < leftX + 3 * regionWidth) {
        return new Velocity(currentVelocity.getDx(), -Math.abs(currentVelocity.getDy()));
    } else if (hitX < leftX + 4 * regionWidth) {
        return Velocity.fromAngleAndSpeed(ACUTE_ANGLE, Math.hypot(currentVelocity.getDx(), currentVelocity.getDy()));
    } else {
        return Velocity.fromAngleAndSpeed(SIXTY_ANGLE, Math.hypot(currentVelocity.getDx(), currentVelocity.getDy()));
    }
}

/**
 * Return the wrapped part of the paddle when it crosses the screen boundary.
 * @return the wrapped rectangle, or null if the paddle is fully within bounds.
 */
public Rectangle getWrappedRectangle() {
    double x = this.rect.getUpperLeft().getX();
    double y = this.rect.getUpperLeft().getY();
    double w = this.rect.getWidth();
    double h = this.rect.getHeight();

    if (x < 10) {
        double overflowWidth = 10 - x;
        return new Rectangle(new Point(MAX_X - 10 - overflowWidth, y), overflowWidth, h);
    }
    if (x + w > MAX_X - 10) {
        double overflowWidth = (x + w) - (MAX_X - 10);
        return new Rectangle(new Point(10, y), overflowWidth, h);
    }
    return null;
}

/**
 * Adds the paddle to the game as both a sprite and a collidable,
 * including a collidable for the wrapped part of the paddle.
 * @param g the game.
 */
public void addToGame(Game g) {
    g.addSprite(this);
    g.addCollidable(this);

    Paddle self = this;
    g.addCollidable(new Collidable() {
        public Rectangle getCollisionRectangle() {
            Rectangle wrapped = self.getWrappedRectangle();
            return wrapped != null ? wrapped : new Rectangle(new Point(-1000, -1000), 1, 1);
        }
        public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
            return self.hit(hitter, collisionPoint, currentVelocity);
        }
    });
}
}