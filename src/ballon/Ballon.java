package ballon;

import board.Way;
import cell.Cell;

/**
 * Abstract representation of a balloon in the game.
 * Manages health, movement along a path, and status effects such as freezing or
 * slowing.
 *
 */
public abstract class Ballon {

    private static int NEXT_ID = 0;

    /** Unique identifier for the balloon instance. */
    protected final int id;

    /** The specific path this balloon follows. */
    protected final Way way;

    /** The cell currently occupied by the balloon. */
    protected Cell current;

    /** Initial resistance/health of the balloon. */
    protected final int resistance;

    /** Current health points remaining. */
    protected int life;

    /** Current movement interval in milliseconds. */
    protected int speed;

    /** Original movement interval before any effects. */
    protected int baseSpeed;

    /** Flag indicating if the balloon reached the end of the path. */
    protected boolean finished;

    /** Index representing the balloon's progress along the Way. */
    protected int progressIndex;

    /** Timestamp of the last successful move. */
    protected long lastMoveTime;

    /** Timestamp until which the balloon remains frozen. */
    protected long frozenUntil;

    /** Timestamp until which the balloon remains slowed. */
    protected long slowedUntil;

    /** Multiplier applied to speed during a slow effect. */
    protected int slowFactor;

    /** Timestamp when the balloon exited the board. */
    protected long exitTime;

    /**
     * Constructor for a Balloon.
     * 
     * @param way        the path to follow
     * @param resistance initial life points
     * @param speed      base movement speed
     * @throws IllegalArgumentException if way is null, resistance is invalid, or
     *                                  speed &lt;= 0
     */
    protected Ballon(Way way, int resistance, int speed) {
        if (way == null)
            throw new IllegalArgumentException("Way cannot be null");
        this.id = NEXT_ID++;
        this.way = way;
        this.current = way.getDepart();
        this.resistance = resistance;
        this.life = resistance;
        this.speed = speed;
        this.baseSpeed = speed;
        this.progressIndex = 0;
        this.finished = false;
    }

    /**
     * Gets the unique ID.
     * 
     * @return the unique ID of the balloon
     */
    public int getId() {
        return id;
    }

    /**
     * Gets current health.
     * 
     * @return current health points
     */
    public int getLife() {
        return life;
    }

    /**
     * Gets initial resistance.
     * 
     * @return initial resistance value
     */
    public int getResistance() {
        return resistance;
    }

    /**
     * Gets current speed.
     * 
     * @return current movement interval
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Sets a new speed.
     * 
     * @param speed the new speed interval
     * @throws IllegalArgumentException if speed is &lt;= 0
     */
    public void setSpeed(int speed) {
        if (speed <= 0)
            throw new IllegalArgumentException("Speed must be positive");
        this.speed = speed;
        this.baseSpeed = speed;
    }

    /**
     * Checks if dead.
     * 
     * @return true if the balloon has no life left
     */
    public boolean isDead() {
        return life <= 0;
    }

    /**
     * Checks if finished.
     * 
     * @return true if the balloon completed its path
     */
    public boolean isFinished() {
        return finished;
    }

    /**
     * Gets current position.
     * 
     * @return the current cell position
     */
    public Cell getPosition() {
        return current;
    }

    /**
     * Gets progress index.
     * 
     * @return the progress index along the path
     */
    public int getProgressIndex() {
        return progressIndex;
    }

    /**
     * Reduces the balloon's life by one.
     */
    public void removeLive() {
        if (life > 0)
            life--;
    }

    /**
     * Applies a freeze effect.
     * 
     * @param t          current game time
     * @param durationMs duration of the freeze
     */
    public void applyFreeze(long t, long durationMs) {
        frozenUntil = Math.max(frozenUntil, t + durationMs);
    }

    /**
     * Checks if frozen.
     * 
     * @param t current game time
     * @return true if frozen
     */
    public boolean isFrozen(long t) {
        return t < frozenUntil;
    }

    /**
     * Applies a slow effect.
     * 
     * @param t          current game time
     * @param durationMs duration of the effect
     * @param factor     slowing multiplier
     */
    public void applySlow(long t, long durationMs, int factor) {
        slowedUntil = Math.max(slowedUntil, t + durationMs);
        this.slowFactor = factor;
    }

    /**
     * Checks if slowed.
     * 
     * @param t current game time
     * @return true if slowed
     */
    public boolean isSlowed(long t) {
        return t < slowedUntil;
    }

    /**
     * Calculates effective speed.
     * 
     * @param t current game time
     * @return the active speed interval
     */
    public int currentSpeed(long t) {
        if (!isSlowed(t))
            return baseSpeed;
        return baseSpeed * slowFactor;
    }

    /**
     * Checks if movement is possible.
     * 
     * @param currentTime current game time
     * @return true if movement is possible
     */
    public boolean canMove(long currentTime) {
        return !finished && !isDead() && !isFrozen(currentTime)
                && (currentTime - lastMoveTime >= currentSpeed(currentTime));
    }

    /**
     * * Gets exit time.
     * 
     * @return the timestamp when the balloon finished the path
     */
    public long getExitTime() {
        return exitTime;
    }

    /**
     * Records last movement time.
     * 
     * @param currentTime current game time
     */
    public void movedAt(long currentTime) {
        lastMoveTime = currentTime;
    }

    /**
     * Advances the balloon.
     * 
     * @param currentTime current game time
     */
    public void move(long currentTime) {
        if (finished)
            return;

        lastMoveTime = currentTime;
        Cell next = way.getNext(current);

        if (next == null) {
            finished = true;
            exitTime = currentTime;
        } else {
            current = next;
            progressIndex++;
        }
    }
}