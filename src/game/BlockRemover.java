package game;

import listeners.HitListener;
import sprites.Ball;
import sprites.Block;

/**
 * A BlockRemover is in charge of removing blocks from the game,
 * as well as keeping count of the number of blocks that remain.
 */
public class BlockRemover implements HitListener {

    private Game game;
    private Counter remainingBlocks;

/**
 * Constructor.
 * @param game the game to remove blocks from.
 * @param remainingBlocks the counter of remaining blocks.
 */
   public BlockRemover(Game game, Counter remainingBlocks) {
    this.game = game;
    this.remainingBlocks = remainingBlocks;
   }

/**
 * Blocks that are hit are removed from the game.
 * @param beingHit the block that was hit.
 * @param hitter the ball that hit the block.
 */
   public void hitEvent(Block beingHit, Ball hitter) {
    hitter.setColor(beingHit.getColor());
    beingHit.removeFromGame(this.game);
    beingHit.removeHitListener(this);
    this.remainingBlocks.decrease(1);
   }
}
