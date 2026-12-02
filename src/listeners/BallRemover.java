package listeners;

import game.Counter;
import game.Game;
import sprites.Ball;
import sprites.Block;

/**
 * A BallRemover is in charge of removing balls from the game,
 * as well as keeping count of the number of balls that remain.
 */
public class BallRemover implements HitListener {

    private Game game;
    private Counter remainingBalls;

/**
 * Constructor.
 * @param game the game to remove balls from.
 * @param remainingBalls the counter of remaining balls.
 */
    public BallRemover(Game game, Counter remainingBalls) {
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

/**
 * Remove the ball from the game when it hits the death region.
 * @param beingHit the block that was hit.
 * @param hitter the ball that hit the block.
 */
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(this.game);
        this.remainingBalls.decrease(1);
    }
}
