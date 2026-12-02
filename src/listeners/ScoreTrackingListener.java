package listeners;

import game.Counter;
import sprites.Ball;
import sprites.Block;

/**
 * A ScoreTrackingListener updates the score counter when blocks are hit and removed.
 */
public class ScoreTrackingListener implements HitListener {

    private Counter currentScore;

    private static final int SCORE = 5;

    /**
     * Constructor.
     * @param scoreCounter the score counter.
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    /**
     * Add points when a block is hit and removed.
     * @param beingHit the block that was hit.
     * @param hitter the ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        this.currentScore.increase(SCORE);
    }
}
