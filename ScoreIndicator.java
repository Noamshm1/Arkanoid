import biuoop.DrawSurface;
import java.awt.Color;
/**
 * This class is used for displaying the score in the game.
 */
public class ScoreIndicator implements Sprite {
    private Counter score;

    /**
     * Constructor for the ScoreIndicator class.
     * @param score is the counter that keeps track of the score.
     */
    public ScoreIndicator(Counter score) {
        this.score = score;
    }
    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawText(350, 18, "Score: " + score.getValue(), 18);
    }
    @Override
    public void timePassed() {
        // No need to update anything per frame
    }
    /**
     * This method adds the score indicator to the game.
     * @param game is the game to which the score indicator will be added.
     */
    public void addToGame(Game game) {
        game.addSprite(this);
    }
}
