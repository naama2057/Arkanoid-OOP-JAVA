package game;

import biuoop.DrawSurface;
import biuoop.GUI;
import collision.Collidable;
import collision.GameEnvironment;
import geometry.Point;
import geometry.Rectangle;
import listeners.BallRemover;
import listeners.ScoreTrackingListener;
import sprites.Ball;
import sprites.Block;
import sprites.Paddle;
import sprites.ScoreIndicator;
import sprites.Sprite;
import sprites.SpriteCollection;

/**
 * Class of the game.
 */
public class Game {
   private SpriteCollection sprites;
   private GameEnvironment environment;
   private Counter remainingBlocks;
   private Counter remainingBalls;
   private Counter score;
   private GUI gui;

    private static final int MAX_X = 800;
    private static final int MAX_Y = 600;
    private static final int WIDTH = 10;
    private static final int RADIUS = 5;
    private static final int BLOCK_WIDTH = 50;
    private static final int BLOCK_HEIGT = 20;
    private static final int SCORE_BAR_HEIGHT = 20;
    private static final int START_Y = 150;
    private static final int NUM_BLOCKS = 12;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGT = 30;
    private static final int PADDLE_SPEED = 7;
    private static final int NUM_BALLS = 3;
    private static final int BALL_SPEED_SLOW = 2;
    private static final int BALL_SPEED_FAST = 3;
    private static final int WIN_SCORE = 100;
    private static final int FRAME_PER_SECOND = 60;


/**
 * Constructor. Creates a new game with an empty sprite collection
 * and an empty game environment.
 */
    public Game() {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
    }

/**
 * Add collidable to the game.
 * @param c new collidabla.
 */
   public void addCollidable(Collidable c) {
    this.environment.addCollidable(c);
   }

/**
 * Remove collidable from the game.
 * @param c the collidable to remove.
 */
    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);
    }

/**
 * Add sprite to the Game.
 * @param s new sprite.
 */
   public void addSprite(Sprite s) {
    this.sprites.addSprite(s);
   }

/**
 * Remove sprite from the game.
 * @param s the sprite to remove.
 */
    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);
    }

/**
 * reates a ball with the given position and velocity and adds it to the game.
 * @param x the x position.
 * @param y the y position.
 * @param dx the x velocity.
 * @param dy the y velocity.
 */
    private void addBall(int x, int y, int dx, int dy) {
        Ball ball = new Ball(new Point(x, y), RADIUS, java.awt.Color.WHITE);
        ball.setVelocity(dx, dy);
        ball.setEnvironment(this.environment);
        ball.addToGame(this);
    }

/**
 * Initializes a new game: creates the blocks, balls, paddle and walls,
 * and adds them to the game.
 */
    public void initialize() {
        this.gui = new GUI("Arkanoid", MAX_X, MAX_Y);
        createWalls();
        createScore();
        createBlocks();
        createPaddle();
        createBalls();
    }

/**
 * Creates the walls and score bar and adds them to the game.
 */
    private void createWalls() {
        Block topWall = new Block(new Rectangle(
            new Point(-WIDTH, SCORE_BAR_HEIGHT - WIDTH), MAX_X + 2 * WIDTH, 2 * WIDTH), java.awt.Color.GRAY);
        Block leftWall = new Block(new Rectangle(
            new Point(-WIDTH, WIDTH), 2 * WIDTH, MAX_Y), java.awt.Color.GRAY);
        Block rightWall = new Block(new Rectangle(
            new Point(MAX_X - WIDTH, WIDTH), 2 * WIDTH, MAX_Y), java.awt.Color.GRAY);
        topWall.addToGame(this);
        leftWall.addToGame(this);
        rightWall.addToGame(this);
    }

/**
 * Creates the score counter and score indicator and adds them to the game.
 */
    private void createScore() {
        Block scoreBar = new Block(new Rectangle(
            new Point(0, 0), MAX_X, SCORE_BAR_HEIGHT), java.awt.Color.WHITE);
        scoreBar.addToGame(this);
        this.sprites.addSprite(scoreBar);
        this.score = new Counter(0);
        ScoreIndicator scoreIndicator = new ScoreIndicator(this.score);
        scoreIndicator.addToGame(this);


    }

/**
 * Creates the blocks and adds them to the game.
 */
    private void createBlocks() {
        java.awt.Color[] colors = {
            java.awt.Color.GRAY, java.awt.Color.RED, java.awt.Color.YELLOW,
            java.awt.Color.BLUE, java.awt.Color.PINK, java.awt.Color.GREEN
        };
        this.remainingBlocks = new Counter(0);
        BlockRemover blockRemover = new BlockRemover(this, this.remainingBlocks);
        ScoreTrackingListener scoreListener = new ScoreTrackingListener(this.score);
        for (int row = 0; row < 6; row++) {
            int numBlocks = NUM_BLOCKS - row;
            int startX = MAX_X - WIDTH - numBlocks * BLOCK_WIDTH;
            for (int col = 0; col < numBlocks; col++) {
                Block block = new Block(
                    new Rectangle(new Point(startX + col * BLOCK_WIDTH, START_Y + row * BLOCK_HEIGT),
                        BLOCK_WIDTH, BLOCK_HEIGT), colors[row]);
                block.addToGame(this);
                block.addHitListener(blockRemover);
                block.addHitListener(scoreListener);
                this.remainingBlocks.increase(1);
            }
        }
    }

/**
 * Creates the paddle and adds it to the game.
 */
    private void createPaddle() {
        biuoop.KeyboardSensor keyboard = gui.getKeyboardSensor();
        Paddle paddle = new Paddle(keyboard, new Rectangle(new Point(
            (MAX_X - PADDLE_WIDTH) / 2, MAX_Y - WIDTH - PADDLE_HEIGT), PADDLE_WIDTH, PADDLE_HEIGT),
        java.awt.Color.YELLOW, PADDLE_SPEED);
        paddle.addToGame(this);
    }

/**
 * Creates the balls and death region and adds them to the game.
 */
    private void createBalls() {
        this.remainingBalls = new Counter(NUM_BALLS);
        BallRemover ballRemover = new BallRemover(this, this.remainingBalls);
        Block deathRegion = new Block(new Rectangle(
            new Point(-WIDTH, MAX_Y + WIDTH), MAX_X + 2 * WIDTH, 2 * WIDTH), java.awt.Color.BLUE);
        deathRegion.addToGame(this);
        deathRegion.addHitListener(ballRemover);
        addBall(MAX_X / 2, MAX_X / 2, BALL_SPEED_SLOW, -BALL_SPEED_SLOW);
        addBall(MAX_Y / 2, MAX_Y / 2, -BALL_SPEED_SLOW, -BALL_SPEED_SLOW);
        addBall(MAX_X / 3, MAX_Y / 2, BALL_SPEED_SLOW, -BALL_SPEED_FAST);
    }


/**
 * Runs the game animation loop until there are no more balls or no more blocks.
 * Prints the result to the console and closes the GUI when done.
 */
   public void run() {
   biuoop.Sleeper sleeper = new biuoop.Sleeper();
   int millisecondsPerFrame = 1000 / FRAME_PER_SECOND;
   while (this.remainingBalls.getValue() > 0 && this.remainingBlocks.getValue() > 0) {
      long startTime = System.currentTimeMillis();

      DrawSurface d = gui.getDrawSurface();
      d.setColor(java.awt.Color.DARK_GRAY);
      d.fillRectangle(0, 0, MAX_X, MAX_Y);
      this.sprites.drawAllOn(d);
      gui.show(d);
      this.sprites.notifyAllTimePassed();

      long usedTime = System.currentTimeMillis() - startTime;
      long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
      if (milliSecondLeftToSleep > 0) {
          sleeper.sleepFor(milliSecondLeftToSleep);
      }
   }

   if (this.remainingBlocks.getValue() == 0) {
        this.score.increase(WIN_SCORE);
        System.out.println("You Win!\nYour score is: " + this.score.getValue());
    } else {
        System.out.println("Game Over.\nYour score is: " + this.score.getValue());
    }

    gui.close();
}
}

