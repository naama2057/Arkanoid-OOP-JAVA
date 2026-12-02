package sprites;

import biuoop.DrawSurface;

/**
 * Sprite interface.
 */
public interface Sprite {
/**
* Draw the sprite to the screen.
* @param d the draw surface.
*/
    void drawOn(DrawSurface d);

/**
* Notify the sprite that time has passed.
*/
    void timePassed();
}
