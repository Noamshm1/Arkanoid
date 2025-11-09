/**
 * This class is used for tracking the score in a game.
 */
public class ScoreTrackingListener implements HitListener {
    // The fields of the class.
    private Counter scoreCounter;
    /**
     * Constructor for the ScoreTrackingListener.
     *
     * @param scoreCounter the counter that keeps track of the score
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.scoreCounter = scoreCounter;
    }
    /**
     * This method is called whenever a block is hit.
     * It increases the score by 5 points.
     * @param beingHit the block that was hit
     * @param hitter   the ball that hit the block
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        // Increase the score by 5 points.
        this.scoreCounter.increase(5);
    }
}
