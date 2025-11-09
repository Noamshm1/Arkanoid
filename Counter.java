/**
 * This class represents a simple counter that can be increased or decreased.
 * We can also get the current value of the counter.
 */
public class Counter {
    // The field of the class that holds the count value.
    private int count;
    /**
     * Constructor to initialize the counter.
     */
    public Counter() {
        this.count = 0;
    }
    /**
     * Adds a number to the counter.
     *
     * @param number the number to add
     */
    public void increase(int number) {
        this.count += number;
    }
    /**
     * Decreases the counter by the given number.
     *
     * @param number the number to decrease by
     */
    public void decrease(int number) {
        this.count -= number;
    }
    /**
     * Gets the current value of the counter.
     *
     * @return the current count
     */
    public int getValue() {
        return this.count;
    }
    /**
     * Sets the counter to a specific value.
     * @param value the value to set the counter to
     */
    public void setValue(int value) {
        this.count = value;
    }
}
