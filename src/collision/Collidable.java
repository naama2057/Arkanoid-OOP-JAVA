package collision;

import game.Velocity;
import geometry.Point;
import geometry.Rectangle;
import sprites.Ball;

/**
 * Collidable interface.
 */
public interface Collidable {
    /**
     * Return the collision shape of the object.
     * @return rectangle.
     */
    Rectangle getCollisionRectangle();

    /**
     * Notify the object that we collided with it.
     * @param hitter the ball that hit the object.
     * @param collisionPoint the point of collision.
     * @param currentVelocity the current velocity.
     * @return the new velocity after the hit.
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}

