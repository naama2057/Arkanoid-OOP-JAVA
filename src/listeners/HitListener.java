package listeners;

import sprites.Block;
import sprites.Ball;

/**
* HitListener interface.
*/
public interface HitListener {

/**
* This method is called whenever the beingHit object is hit.
* @param beingHit the block that was hit.
* @param hitter the ball that hit the block.
*/
    void hitEvent(Block beingHit, Ball hitter);

}
