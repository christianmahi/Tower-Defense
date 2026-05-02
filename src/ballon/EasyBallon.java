package ballon;

import board.Way;

/**
 * Represents an Easy Balloon with low resistance (1) and standard speed (2000ms).
 *
 */
public class EasyBallon extends Ballon {
    /**
     * Constructs an EasyBalloon.
     * @param way the path to follow
     */
    public EasyBallon(Way way) {
        super(way, 1, 2000);
    }
}