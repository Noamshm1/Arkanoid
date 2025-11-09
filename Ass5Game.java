/**
 * This is the main class for the game.
 */
public class Ass5Game {
    /**
     * The main method initializes the game and starts it.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Create a new game instance and initialize it.
        Game game = new Game();
        game.initialize();
        // Run the game.
        game.run();
    }
}