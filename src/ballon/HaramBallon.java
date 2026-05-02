package ballon;

import board.Way;

/**
 * Represents a Difficult Balloon with high resistance (4) and slower movement speed (3000ms).
 *
 */
public class HaramBallon extends Ballon {
    /**
     * Constructs a HaramBalloon.
     * @param way the path to follow
     */
    public HaramBallon(Way way) {
        super(way, 4, 3000);
    }
}