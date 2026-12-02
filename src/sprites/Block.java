package sprites;


import java.awt.Color;

import biuoop.DrawSurface;
import collision.Collidable;
import game.Game;
import game.Velocity;
import geometry.Point;
import geometry.Rectangle;
import listeners.HitListener;
import listeners.HitNotifier;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a block in the game, which is a collidable rectangle
 * that notifies listeners when hit by a ball of a different color.
 */
public class Block implements Collidable, Sprite, HitNotifier {

    private Rectangle rect;
    private Color color;
    private List<HitListener> hitListeners = new ArrayList<HitListener>();


    private static final double EPSILON = 0.00001;

/**
 * Consractor.
 * @param rect rectangle.
 * @param color color of the block.
 */
    public Block(Rectangle rect, Color color) {
        this.rect = rect;
        this.color = color;
    }

/**
 * Return the collision rectangle.
 * @return rectangle.
 */
   public Rectangle getCollisionRectangle() {
        return this.rect;
}

/**
 * Get the color of the block.
 * @return the color.
 */
    public java.awt.Color getColor() {
        return this.color;
    }

/**
 * Notify the object that we collided with it.
 * @param hitter the ball that hit the block.
 * @param collisionPoint point of collision.
 * @param currentVelocity current velocity.
 * @return the new velocity after the hit.
 */
public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
    double newDx = currentVelocity.getDx();
    double newDy = currentVelocity.getDy();

    double topY    = rect.getUpperLeft().getY();
    double bottomY = rect.getX3().getY();
    double leftX   = rect.getUpperLeft().getX();
    double rightX  = rect.getX4().getX();

    boolean hitTopOrBottom = Math.abs(collisionPoint.getY() - topY) < EPSILON
                          || Math.abs(collisionPoint.getY() - bottomY) < EPSILON;
    boolean hitLeftOrRight = Math.abs(collisionPoint.getX() - leftX) < EPSILON
                          || Math.abs(collisionPoint.getX() - rightX) < EPSILON;

    if (hitTopOrBottom && hitLeftOrRight) {
        if (Math.abs(currentVelocity.getDy()) >= Math.abs(currentVelocity.getDx())) {
            newDy = -newDy;
        } else {
            newDx = -newDx;
        }
        return new Velocity(newDx, newDy);
    }

    if (hitTopOrBottom) {
        newDy = -newDy;
    }
    if (hitLeftOrRight) {
        newDx = -newDx;
    }

    if (!ballColorMatch(hitter)) {
        this.notifyHit(hitter);
    }
    return new Velocity(newDx, newDy);
}

/**
 * Draw block.
 * @param d board.
 */
   public void drawOn(DrawSurface d) {
    this.rect.drawOn(d, this.color);
    d.setColor(java.awt.Color.BLACK);
    d.drawRectangle((int) this.rect.getUpperLeft().getX(),
                    (int) this.rect.getUpperLeft().getY(),
                    (int) this.rect.getWidth(),
                    (int) this.rect.getHeight());
}

/**
 * When time passed.
 */
    public void timePassed() {
    }

/**
 * Add new block to the game.
 * @param g game.
 */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
}

/**
 * Remove this block from the game.
 * @param game the game to remove from.
 */
    public void removeFromGame(Game game) {
        game.removeCollidable(this);
        game.removeSprite(this);
}

/**
 * Notify all listeners about a hit event.
 * @param hitter the ball that hit the block.
 */
    private void notifyHit(Ball hitter) {
        List<HitListener> listeners = new ArrayList<HitListener>(this.hitListeners);
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

/**
 * Add hl as a listener to hit events.
 * @param hl the hit listener to add.
 */
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }

/**
 * Remove hl from the list of listeners to hit events.
 * @param hl the hit listener to remove.
 */
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }

/**
 * Check if the ball color matches the block color.
 * @param ball the ball to check.
 * @return true if colors match, false otherwise.
 */
    public boolean ballColorMatch(Ball ball) {
        return this.color.equals(ball.getColor());
    }
}
