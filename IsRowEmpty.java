import java.util.List;

/**
 * This class is used for checking if a row got empty in a game.
 */
public class IsRowEmpty implements HitListener {
    private List<Block>[] rows;
    private Counter score;
    /**
     * Constructor for the IsRowEmpty class.
     *
     * @param rowBlocks is an array of lists of blocks, where each list represents a row of blocks.
     * @param score     is a counter that keeps track of the score.
     */
    public IsRowEmpty(List<Block>[] rowBlocks, Counter score) {
        this.rows = rowBlocks;
        this.score = score;
    }

    /**
     * This method is called whenever a block is hit.
     * @param beingHit the Block that was hit
     * @param hitter the Ball that hit the object
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        // get the y-coordinate of the block that was hit and calculate the row index.
        int y = (int) beingHit.getCollisionRectangle().getUpperLeft().getY();
        int rowIndex = (y - 200) / 20;
        // Check if the row index is valid.
        if (rowIndex < 0 || rowIndex >= rows.length) {
            return;
        }
        // Remove the block from the corresponding row.
        List<Block> row = rows[rowIndex];
        row.remove(beingHit);
        // If the row is empty, increase the score.
        if (row.isEmpty()) {
            score.increase(100);
        }
    }
}
