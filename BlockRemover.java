/**
 * BlockRemover is in charge of removing blocks from the game, as well as keeping count
 * of the number of blocks that remain.
 */
public class BlockRemover  implements HitListener {
    // The fields of the class.
    private Game game;
    private Counter remainingBlocks;
    /**
     * Constructor of the class.
     * @param game is the game that the block remover is part of.
     * @param remainingBlocks is the counter for the remaining blocks.
     */
    public BlockRemover(Game game, Counter remainingBlocks) {
        this.game = game;
        this.remainingBlocks = remainingBlocks;
    }
    /**
     * This method is called whenever a block is hit.
     * It removes the block from the game and decreases the count of remaining blocks.
     * @param beingHit is the block that was hit
     * @param hitter is the ball that hit the block
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        // Remove the block from the game.
        this.game.removeSprite(beingHit);
        this.game.removeCollidable(beingHit);
        // Decrease the count of remaining blocks.
        this.remainingBlocks.decrease(1);
        // remove the listeners from the block.
        beingHit.removeHitListener(this);
    }
}
