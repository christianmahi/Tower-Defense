package ballon;

import board.Way;

/**
 * Represents a Mid-level Balloon with balanced resistance (2) and standard speed (2000ms).
 *
 */
public class MidBallon extends Ballon {
    /**
     * Constructs a MidBallon.
     * @param way the path to follow
     */
    public MidBallon(Way way) {
        super(way, 2, 2000);
    }
}