package sprites;
import geometry.Point;
import geometry.Line;
import biuoop.DrawSurface;
import collision.CollisionInfo;
import collision.GameEnvironment;
import game.Game;
import game.Velocity;

/**
 * Represents a ball in the game, with a center point, radius and color.
 */
public class Ball implements Sprite {

    private static final int MAX_X = 800;
    private static final int MAX_Y = 600;
    private static final double WIDTH = 20;
    private static final double EPSILON = 0.0001;


    private Point center;
    private int radius;
    private java.awt.Color color;
    private Velocity velocity;
    private GameEnvironment environment;

/**
 * Constructs a ball with the given center, radius and color.
 * @param center the center point of the ball.
 * @param r the radius of the ball.
 * @param color the color of the ball.
 */
   public Ball(Point center, int r, java.awt.Color color) {
    this.center = center;
    this.radius = r;
    this.color = color;
    this.velocity = new Velocity(0, 0);
   }

/**
 * Returns the x coordinate of the ball's center.
 * @return the x coordinate.
 */
   public int getX() {
    return (int) this.center.getX();
   }

/**
 * Returns the y coordinate of the ball's center.
 * @return the y coordinate.
 */
   public int getY() {
    return (int) this.center.getY();
   }

/**
 * Returns the y coordinate of the ball's center.
 * @return the y coordinate.
 */
   public int getSize() {
    return this.radius;
   }

/**
 * Returns the color of the ball.
 * @return the color.
 */
   public java.awt.Color getColor() {
    return this.color;
   }

/**
 * Sets the color of the ball.
 * @param color the new color.
 */
    public void setColor(java.awt.Color color) {
        this.color = color;
    }

/**
 * Draws the ball on the given DrawSurface.
 * @param surface the draw surface.
 */
   public void drawOn(DrawSurface surface) {
    surface.setColor(this.getColor());
    surface.fillCircle(this.getX(), this.getY(), this.getSize());
   }

/**
 * Sets the velocity of the ball.
 * @param v the new velocity.
 */
   public void setVelocity(Velocity v) {
    this.velocity = v;
   }

/**
 * Sets the velocity of the ball by dx and dy.
 * @param dx the change in x.
 * @param dy the change in y.
 */
   public void setVelocity(double dx, double dy) {
    this.velocity = new Velocity(dx, dy);
   }

/**
 * Returns the velocity of the ball.
 * @return the velocity.
 */
   public Velocity getVelocity() {
    return this.velocity;
   }

/**
 * Returns the game environment of the ball.
 * @return the game environment.
 */
   public GameEnvironment getEnvironment() {
    return this.environment;
   }

/**
 * Sets the game environment of the ball.
 * @param environment the game environment.
 */
   public void setEnvironment(GameEnvironment environment) {
    this.environment = environment;
   }

/**
 * Moves the ball one step, handling collisions with objects in the environment.
 */
public void moveOneStep() {
    Point nextPos = this.getVelocity().applyToPoint(this.center);
    Line trajectory = new Line(this.center, nextPos);

    CollisionInfo info = this.environment.getClosestCollision(trajectory);

    if (info == null) {
        this.center = nextPos;
        return;
    }

    Velocity newVelocity = info.collisionObject().hit(this, info.collisionPoint(), this.velocity);

    double oldDx = this.velocity.getDx();
    double oldDy = this.velocity.getDy();
    double push = this.radius + 1.0;

    double offsetX = 0;
    double offsetY = 0;

    if (Math.signum(newVelocity.getDx()) != Math.signum(oldDx) && Math.abs(oldDx) > EPSILON) {
        offsetX = -Math.signum(oldDx) * push;
    }
    if (Math.signum(newVelocity.getDy()) != Math.signum(oldDy) && Math.abs(oldDy) > EPSILON) {
        offsetY = -Math.signum(oldDy) * push;
    }

    this.center = new Point(
        info.collisionPoint().getX() + offsetX,
        info.collisionPoint().getY() + offsetY);
    this.velocity = newVelocity;

    if (this.center.getX() < WIDTH) {
        this.center = new Point(WIDTH + 1, this.center.getY());
        this.velocity = new Velocity(Math.abs(this.velocity.getDx()), this.velocity.getDy());
    }
    if (this.center.getX() > MAX_X - WIDTH) {
        this.center = new Point(MAX_X - WIDTH - 1, this.center.getY());
        this.velocity = new Velocity(-Math.abs(this.velocity.getDx()), this.velocity.getDy());
    }
    if (this.center.getY() - this.radius < WIDTH) {
        this.center = new Point(this.center.getX(), WIDTH + 1);
        this.velocity = new Velocity(this.velocity.getDx(), Math.abs(this.velocity.getDy()));
    }
}

/**
 * Notifies the ball that time has passed and moves it one step.
 */
    public void timePassed() {
        moveOneStep();
    }

/**
 * Adds the ball to the given game.
 * @param g the game.
 */
    public void addToGame(Game g) {
        g.addSprite(this);
}

/**
 * Removes the ball from the given game.
 * @param game the game.
 */
    public void removeFromGame(Game game) {
        game.removeSprite(this);
    }

}
