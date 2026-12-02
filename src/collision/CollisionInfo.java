package collision;

import geometry.Point;

/**
 * Class of the collision information.
 */
public class CollisionInfo {

    private Point collisionPoint;
    private Collidable collisionObject;

/**
 * Constractor.
 * @param collisionPoint
 * @param collisionObject
 */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
        this.collisionPoint = collisionPoint;
        this.collisionObject = collisionObject;
   }

/**
 * Get the collidable point of the collision.
 * @return the collision point.
 */
    public Point collisionPoint() {
        return this.collisionPoint;
   }

/**
 * Get the collidable object involved in the collision.
 * @return the collision object.
 */
   public Collidable collisionObject() {
    return this.collisionObject;
   }
}