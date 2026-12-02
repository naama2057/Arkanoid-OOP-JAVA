package game;

/**
 * A simple counter class.
 */
public class Counter {

    private int count;

/**
 * Constructor.
 * @param startCount the initial count.
 */
    public Counter(int startCount) {
        this.count = startCount;
    }

/**
 * Add number to current count.
 * @param number the number to add.
 */
    public void increase(int number) {
        this.count += number;
    }

/**
 * Subtract number from current count.
 * @param number the number to subtract.
 */
    public void decrease(int number) {
        this.count -= number;
    }

/**
 * Get current count.
 * @return the current count.
 */
    public int getValue() {
        return this.count;
    }
}
