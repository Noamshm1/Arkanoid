/**
 * This class is used to remove balls from the game, as well as keeping track of the number of balls that remain.
 */
public class BallRemover implements HitListener {
    // The fields of the class.
    private Game game;
    private Counter remainingBalls;

    /**
     * Constructor of the class.
     *
     * @param game is the game that the ball remover is part of.
     * @param remainingBalls is the counter for the remaining balls.
     */
    public BallRemover(Game game, Counter remainingBalls) {
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    /**
     * This method is called whenever a ball is hit.
     * It removes the ball from the game and decreases the count of remaining balls.
     *
     * @param beingHit is the block that was hit
     * @param hitter   is the ball that hit the block
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        // Remove the ball from the game.
        this.game.removeSprite(hitter);
        // Decrease the count of remaining balls.
        this.remainingBalls.decrease(1);
        // remove the listeners from the ball.
        hitter.removeHitListener(this);
    }
}
