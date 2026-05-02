package tower;

import ballon.Ballon;
import cell.Cell;
import java.util.List;

/**
 * Abstract base class for all towers. 
 * Manages core statistics like position, cost, and firing logic.
 */
public abstract class Tour {

    /** The grid position of the tower. */
    protected final Cell position;
    /** The gold cost to build this tower. */
    protected final int cost;
    /** The attack range radius. */
    protected int range;
    /** The cooldown between shots in milliseconds. */
    protected int cadenceMs;
    /** The type of projectile this tower fires. */
    protected Projectile projectile;
    /** The timestamp of the last shot fired. */
    protected long lastShotTime;

    /**
     * Base constructor for a tower.
     * @param position placement cell
     * @param cost build cost
     * @param range attack radius
     * @param cadenceMs fire rate delay
     * @param projectile projectile stats
     */
    protected Tour(Cell position, int cost, int range, int cadenceMs, Projectile projectile) {
        this.position = position;
        this.cost = cost;
        this.range = range;
        this.cadenceMs = cadenceMs;
        this.projectile = projectile;
        this.lastShotTime = -cadenceMs;
    }

    public Cell getPosition() {
        return position;
    }
    
    /**
     * Calculates Manhattan distance to a cell.
     * @param c target cell
     * @return distance as an integer
     */
    public int distanceTo(Cell c) {
        return Math.abs(position.getIndex1() - c.getIndex1())
                + Math.abs(position.getIndex2() - c.getIndex2());
    }

    /**
     * Checks if a target is within the tower's range.
     * @param c target cell
     * @return true if within range
     */
    public boolean inRange(Cell c) {
        if (range == Integer.MAX_VALUE) return true;
        return distanceTo(c) * 50 <= range;
    }

    /**
     * Selects the target balloon that has progressed the most along the path.
     * @param ballons list of candidates
     * @return the most advanced balloon in range, or null
     */
    protected Ballon chooseTarget(List<Ballon> ballons) {
        Ballon best = null;
        int bestProgress = -1;
        for (Ballon b : ballons) {
            if (b == null || b.isDead() || b.isFinished()) continue;
            if (!inRange(b.getPosition())) continue;
            if (b.getProgressIndex() > bestProgress) {
                bestProgress = b.getProgressIndex();
                best = b;
            }
        }
        return best;
    }

    /**
     * Checks if the tower is ready to fire based on cadence.
     * @param t current game time
     * @return true if ready
     */
    protected boolean canShoot(long t) { return t - lastShotTime >= cadenceMs; }

    /**
     * Updates the last shot timer.
     * @param t current game time
     */
    protected void markShot(long t) { lastShotTime = t; }

    /**
     * Abstract method to define specific tower behavior.
     * @param t current game time
     * @param ballons active balloons
     */
    public abstract void act(long t, List<Ballon> ballons);

    /**
     * Returns the position.
     */

    public Cell getPositon(){
        return this.position;
    }

    /**
     * Returns the cost.
     */

    public int getCost(){
        return this.cost;
    }

    /**
     * Returns the range.
     */

    public int getRange(){
        return this.range;
    }

     /**
     * Returns the cadence.
     */

    public int getCadenceMs(){
        return this.cadenceMs;
    }

     /**
     * Returns the projectile.
     */

    public Projectile getProjectile(){
        return this.projectile;
    }

      /**
     * Returns the lastShotTime.
     */

    public long getLastShotTime(){
        return this.lastShotTime;
    }

}