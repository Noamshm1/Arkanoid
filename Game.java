import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import biuoop.Sleeper;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The Game class is the class where the balls and blocks are created, and the game is run.
 * It is called in the main method in the Ass5Game class, and it basically runs the game.
 */
public class Game {
    // The fields of the class.
    private SpriteCollection sprites;
    private GameEnvironment environment;
    private GUI gui;
    private KeyboardSensor keyboard;
    private Counter blockCounter;
    private Counter ballCounter;
    private Counter scoreCounter;
    private List<Block>[] rows = new ArrayList[6];
    /**
     * Constructor for the Game class.
     * It initializes the sprite collection, game environment, GUI, and keyboard sensor.
     */
    public Game() {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
        this.gui = new GUI("Ass5Game", 800, 600);
        this.keyboard = gui.getKeyboardSensor();
        this.blockCounter = new Counter();
        this.ballCounter = new Counter();
        this.scoreCounter = new Counter();
        this.rows = new ArrayList[6];
    }
    /**
     * A method that adds a collidable object to the game environment.
     * @param c is the collidable object to add.
     */
    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }
    /**
     * A method that adds a sprite to the game.
     * @param s is the sprite to add.
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }
    /**
     * A method that initializes the game - creates the blocks, borders, paddle, and balls.
     */
    public void initialize() {
        // Create a BlockRemover object that holds a reference to the counter.
        blockCounter.setValue(42);
        BlockRemover blockRemover = new BlockRemover(this, this.blockCounter);
        // Create and add blocks
        createBlocks(blockRemover);
        // Create and add borders
        createBorders();
        // Create and add paddle
        Paddle paddle = new Paddle(new Rectangle(new Point(350, 565), 65, 15),
                Color.ORANGE, keyboard);
        paddle.addToGame(this);
        // Initialize the ball counter, and the BallRemover that will handle the removal of balls
        // when they hit the death region.
        this.ballCounter.setValue(3);
        BallRemover ballRemover = new BallRemover(this, this.ballCounter);
        // Create and add the first ball to the game.
        Ball ball1 = new Ball(new Point(50, 50), 5, Color.GRAY);
        ball1.setVelocity(Velocity.fromAngleAndSpeed(300, 5));
        ball1.setGameEnvironment(this.environment);
        ball1.addToGame(this);
        // Add a BallRemover to the first ball.
        ball1.addHitListener(ballRemover);
        // Create and add the second ball to the game.
        Ball ball2 = new Ball(new Point(500, 80), 5, Color.GRAY);
        ball2.setVelocity(Velocity.fromAngleAndSpeed(330, 5));
        ball2.setGameEnvironment(this.environment);
        ball2.addToGame(this);
        // Add a BallRemover to the second ball.
        ball2.addHitListener(ballRemover);
        // Add another ball to the game.
        Ball ball3 = new Ball(new Point(400, 100), 5, Color.GRAY);
        ball3.setVelocity(Velocity.fromAngleAndSpeed(50, 5));
        ball3.setGameEnvironment(this.environment);
        ball3.addToGame(this);
        // Add a BallRemover to the third ball.
        ball3.addHitListener(ballRemover);
        // Add the death block to the game.
        Block deathBlock = new Block(new Rectangle(new Point(0, 620), 800, 20),
                Color.BLACK);
        deathBlock.addToGame(this);
        // Add a HitListener to the death block to remove balls when they hit it.
        deathBlock.addHitListener(ballRemover);
        // Create a score counter, score indicator, score tracking listener, and a row tracker.
        scoreCounter.setValue(0);
        ScoreIndicator scoreIndicator = new ScoreIndicator(this.scoreCounter);
        scoreIndicator.addToGame(this);
        ScoreTrackingListener scoreTrackingListener = new ScoreTrackingListener(this.scoreCounter);
        IsRowEmpty rowTracker = new IsRowEmpty(rows, this.scoreCounter);
        // Add the score tracking listener and the row tracker to all blocks.
        for (List<Block> row : rows) {
            for (Block block : row) {
                block.addHitListener(scoreTrackingListener);
                block.addHitListener(rowTracker);
            }
        }
    }
    /**
     * A method that creates the blocks in the game.
     * It creates a set of blocks with different colors and positions.
     * @param blockRemover is the BlockRemover that will handle the removal of blocks when hit.
     */
    private void createBlocks(BlockRemover blockRemover) {
        // Initialize the colors of the blocks.
        Color[] colors = {Color.GRAY, Color.RED, Color.YELLOW, Color.BLUE, Color.PINK, Color.GREEN};
        // Define the number of rows for the block pattern.
        int numRows = 6;
        // Define block dimensions
        int blockWidth = 50;
        int blockHeight = 20;
        // Calculate the maximum number of blocks in the widest row (bottom of the pyramid)
        int maxBlocksInRow = numRows * 2; // For 6 rows, this is 12 blocks
        // determine the center X position for the pyramid
        int pyramidCenterX = 400;
        // Loop through each row to create blocks (from top to bottom for upside-down)
        for (int row = 0; row < numRows; row++) {
            // Calculate the number of blocks in the current row
            int blocksInCurrentRow = (numRows - row) * 2;
            // Calculate the total width of the blocks in the current row
            int currentRowWidth = blocksInCurrentRow * blockWidth;
            // Calculate the starting X position for the current row to center it.
            // We subtract half of the current row's width from the pyramid's center X.
            int startXForCurrentRow = pyramidCenterX - (currentRowWidth / 2);
            // Initialize the row list.
            rows[row] = new ArrayList<>();
            // Loop to create blocks for the current row
            for (int col = 0; col < blocksInCurrentRow; col++) {
                // Calculate the actual X position for the current block
                int xPosition = startXForCurrentRow + col * blockWidth;
                int yPosition = 200 + row * blockHeight; // Y position increases downwards
                // Create the upper left point for the block
                Point upperLeft = new Point(xPosition, yPosition);
                Block block = new Block(new Rectangle(upperLeft, blockWidth, blockHeight), colors[row % colors.length]);
                // Add the block to the game.
                block.addToGame(this);
                // Add a hit listener to the block to remove it when hit.
                block.addHitListener(blockRemover);
                // Add the block to the row list.
                rows[row].add(block);
            }
        }
    }
    /**
     * A method that creates the borders of the game.
     * It creates blocks that represent the borders of the game area.
     */
    private void createBorders() {
        // Create and add the top border.
        Block top = new Block(new Rectangle(new Point(0, 20), 800, 20), Color.BLACK);
        top.addToGame(this);
        // Create and add the left border.
        Block left = new Block(new Rectangle(new Point(0, 20), 20, 580), Color.BLACK);
        left.addToGame(this);
        // Create and add the right border.
        Block right = new Block(new Rectangle(new Point(780, 20), 20, 580), Color.BLACK);
        right.addToGame(this);
    }
    /**
     * A method that runs the game.
     * It creates a loop that continuously draws the sprites and notifies them of time passing.
     */
    public void run() {
        // Initialize the sleeper and the frames per second.
        Sleeper sleeper = new Sleeper();
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        // Create a loop that runs the game, and ends when there are no blocks left.
        while (true) {
            // Initialize the start time.
            long startTime = System.currentTimeMillis();
            // Draw the sprites on the screen.
            DrawSurface d = gui.getDrawSurface();
            this.sprites.drawAllOn(d);
            gui.show(d);
            // Notify all sprites that time has passed.
            this.sprites.notifyAllTimePassed();
            // Check how much time has passed since the start of the loop.
            long usedTime = System.currentTimeMillis() - startTime;
            // Check if the time used is less than the milliseconds per frame, and if so, sleep for the remaining time.
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
            WinTracker winTracker = new WinTracker(this.blockCounter);
            // Check if the game is won, and if so, display a winning message.
            if (winTracker.hasWon()) {
                System.out.println("You Win!\nYour score is: " + this.scoreCounter.getValue());
                gui.close();
            }
            // Check if the block counter is zero, which means there are no blocks left. If so, the dame ends and
            // it exits the program.
            if (this.blockCounter.getValue() == 0 || this.ballCounter.getValue() == 0) {
                System.out.println("Game Over.\nYour score is: " + this.scoreCounter.getValue());
                gui.close();
            }
        }
    }
    /**
     * A method that removes a collidable object from the game environment.
     * @param c is the collidable object to remove.
     */
    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);
    }
    /**
     * A method that removes a sprite from the game.
     * @param s is the sprite to remove.
     */
    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);
    }
}
