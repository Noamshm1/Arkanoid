/**
 * This interface defines a listener for hit events in a game.
 */
public interface HitListener {
    /**
     * This method is called whenever a hit occurs.
     *
     * @param hitter the Ball that hit the object
     * @param beingHit the Block that was hit
     */
    void hitEvent(Block beingHit, Ball hitter);
}
