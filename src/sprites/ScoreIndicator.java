package sprites;

import biuoop.DrawSurface;
import game.Counter;
import game.Game;

/**
 * A ScoreIndicator displays the current score at the top of the screen.
 */
public class ScoreIndicator implements Sprite {

    private Counter score;

    private static final int SCORE_X = 370;
    private static final int SCORE_Y = 15;
    private static final int FONT_SIZE = 15;

/**
 * Constructor.
 * @param score the score counter.
 */
    public ScoreIndicator(Counter score) {
        this.score = score;
    }

/**
 * Draw the score at the top of the screen.
 * @param d the draw surface.
 */
    public void drawOn(DrawSurface d) {
        d.setColor(java.awt.Color.BLACK);
        d.drawText(SCORE_X, SCORE_Y, "Score: " + this.score.getValue(), FONT_SIZE);
    }

/**
 * No action needed on time passed.
 */
    public void timePassed() {
    }

/**
 * Add this indicator to the game.
 * @param g the game.
 */
    public void addToGame(Game g) {
        g.addSprite(this);
    }

}
