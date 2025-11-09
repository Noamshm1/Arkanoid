/**
 * This class is for checking if a player has won the game.
 */
public class WinTracker {
    private Counter blockCounter;

    /**
     * Constructor for WinCheck.
     *
     * @param blockCounter the counter that keeps track of the number of blocks remaining
     */
    public WinTracker(Counter blockCounter) {
        this.blockCounter = blockCounter;
    }
    /**
     * Check if the player has won.
     *
     * @return true if the player has won, false otherwise
     */
    public boolean hasWon() {
        return this.blockCounter.getValue() == 0;
    }
}
