package collision;

import java.util.ArrayList;
import java.util.List;

import geometry.Line;
import geometry.Point;

/**
 * GameEnvironment class holds a collection of collidable objects.
 */
public class GameEnvironment {

    private List<Collidable> collidables;

/**
 * Constractor.
 */
    public GameEnvironment() {
        this.collidables = new ArrayList<Collidable>();
    }

/**
 * Get the list of collidable.
 * @return list of collidable.
 */
    public List<Collidable> getCollidables() {
        return this.collidables;
    }

/**
 * Add collidable to the list.
 * @param c new collidable.
 */
    public void addCollidable(Collidable c) {
        this.collidables.add(c);
    }

/**
 * Remove collidable from the list.
 * @param c the collidable to remove.
 */
    public void removeCollidable(Collidable c) {
        this.collidables.remove(c);
    }

/**
 * Get the closest collision to the start of the trajectory.
 * @param trajectory line.
 * @return the closest collision info.
 */
    public CollisionInfo getClosestCollision(Line trajectory) {
        CollisionInfo closest = null;

        for (int i = 0; i < this.collidables.size(); i++) {
            Collidable c = this.collidables.get(i);
            Point p = trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());

            if (p != null) {
                if (closest == null
                    || p.distance(trajectory.start())
                    < closest.collisionPoint().distance(trajectory.start())) {
                closest = new CollisionInfo(p, c);
            }
        }
    }

    return closest;
}
}
