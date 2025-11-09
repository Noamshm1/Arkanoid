import biuoop.KeyboardSensor;

import java.awt.Color;

/**
 * The Paddle class represents a paddle in the game.
 * A paddle is a block that can move left and right, and it is controlled by the player.
 * It implements the Sprite and Collidable interfaces.
 */
public class Paddle extends Block implements Sprite, Collidable {
    private Rectangle rectangle;
    private KeyboardSensor keyboard;
    /**
     * Constructor for the Paddle class.
     * @param rectangle is the rectangle representing the paddle.
     * @param color is the color of the paddle.
     * @param keyboard is the keyboard sensor for player input.
     */
    public Paddle(Rectangle rectangle, Color color, KeyboardSensor keyboard) {
        super(rectangle, color);
        this.rectangle = rectangle;
        this.keyboard = keyboard;
    }
    /**
     * A method that moves the paddle to the left.
     * If the paddle goes out of bounds, it wraps around to the right side.
     */
    public void moveLeft() {
        // Get the current x coordinate of the paddle's upper left corner.
        double newX = this.rectangle.getUpperLeft().getX() - 5;
        // If the paddle goes out of bounds, wrap around to the right side.
        if (newX < 20) {
            newX = 780 - this.rectangle.getWidth();
        }
        // Update the rectangle of the paddle with the new x coordinate.
        this.rectangle = new Rectangle(new Point(newX, this.rectangle.getUpperLeft().getY()),
                this.rectangle.getWidth(), this.rectangle.getHeight());
    }
    /**
     * A method that moves the paddle to the right.
     * If the paddle goes out of bounds, it wraps around to the left side.
     */
    public void moveRight() {
        // Get the current x coordinate of the paddle's upper left corner.
        double newX = this.rectangle.getUpperLeft().getX() + 5;
        // If the paddle goes out of bounds, wrap around to the left side.
        if (newX + this.rectangle.getWidth() > 780) {
            newX = 20;
        }
        // Update the rectangle of the paddle with the new x coordinate.
        this.rectangle = new Rectangle(new Point(newX, this.rectangle.getUpperLeft().getY()),
                this.rectangle.getWidth(), this.rectangle.getHeight());
    }
    /**
     * A method that checks if left or right keys are pressed and moves the paddle accordingly.
     * This method is called consistently every few milliseconds.
     */
    @Override
    public void timePassed() {
        // Check if the left key is pressed, and if so move the paddle left.
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        }
        // Check if the right key is pressed, and if so move the paddle right.
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }
    /**
     * A method that returns the rectangle of the paddle.
     * @return the rectangle of the paddle.
     */
    @Override
    public Rectangle getCollisionRectangle() {
        // Return the rectangle of the paddle.
        return this.rectangle;
    }
    /**
     * A method that handles a collision with the paddle.
     * @param hitter is the ball that hit the paddle.
     * @param collisionPoint is the point of collision.
     * @param currentVelocity is the current velocity of the object of the ball.
     * @return the new velocity after the hit.
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        // Determine the new velocity based on the collision point. The paddle is divided into 5 equal sections.
        double sectionWidth = this.rectangle.getWidth() / 5;
        // Determine which section the collision point is in, where 0 is the leftmost section.
        int section = (int) ((collisionPoint.getX() - this.rectangle.getUpperLeft().getX()) / sectionWidth);
        // Calculate the new velocity based on the section.
        int angle = 0;
        switch (section) {
            case 0:
                angle = -60;
                break;
            case 1:
                angle = -30;
                break;
            case 2:
                // Reverse the y component of the velocity to as if the paddle is a block.
                currentVelocity.setDy(-currentVelocity.getDy());
                // Return the updated velocity.
                return currentVelocity;
            case 3:
                angle = 30;
                break;
            case 4:
                angle = 60;
                break;
            default:
                angle = 60;
                break;
        }
        // Calculate the new velocity based on the angle.
        return Velocity.fromAngleAndSpeed(angle, currentVelocity.getSpeed());
    }
}