import game.Game;

/**
 * The main class of the Arkanoid game.
 * @author Naama Eisner
 * 213928088
 */
public class Ass5Game {

/**
 * Creates and runs the game.
 * @param args command line arguments (not used).
 */
    public static void main(String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}
