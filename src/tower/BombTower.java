package tower;

import ballon.Ballon;
import cell.Cell;
import java.util.List;

/**
 * Represents a tower that deals Area of Effect (AoE) damage using bombs.
 */
public class BombTower extends Tour {

    boolean cadenceUp = false;
    boolean powerUp = false;
    boolean rangeUp = false;
    boolean extra = false;

    /**
     * Constructs a BombTower at the specified position.
     * @param position the grid cell where the tower is placed
     */
    public BombTower(Cell position) {
        super(position, 600, 150, 1800, new Projectile("bomb", 2, Effect.A_DISTANCE));
    }

    /**
     * Attacks balloons within range, dealing splash damage to those near the target.
     * @param t current game time
     * @param ballons list of active balloons
     */
    @Override
    public void act(long t, List<Ballon> ballons) {
        if (!canShoot(t)) return;
        Ballon target = chooseTarget(ballons);
        if (target == null) return;

        for (Ballon b : ballons) {
            if (b == null || b.isDead() || b.isFinished()) continue;
            if (!inRange(b.getPosition())) continue;

            int dist = Math.abs(b.getPosition().getIndex1() - target.getPosition().getIndex1())
                     + Math.abs(b.getPosition().getIndex2() - target.getPosition().getIndex2());
            
            if (dist <= 1) {
                for (int i = 0; i < projectile.getDegat(); i++) {
                    b.removeLive();
                    if (b.isDead()) break;
                }
            }
        }
        markShot(t);
    }

    /** Increase cadence. */
    public void levelUpCadence() {
        cadenceMs = (int) (cadenceMs * 1.25);
    }

    /** Increase range. */
    public void levelUpRange() {
        range = (int) (range * 1.50);
    }

    /** Decrease cadence. */
    public void levelDownCadence() {
        cadenceMs = (int) (cadenceMs * 0.75);
    }

    /** Decrease range. */
    public void levelDownRange() {
        range = (int) (range * 0.50);
    }


    /** Apply evolution. */
    public void applyEvolution(int evolutionType) {
        switch (evolutionType) {
            case 1:
                if (!cadenceUp) {
                    levelUpCadence();
                    cadenceUp = true;
                }
                break;
            case 2:
                if (!powerUp) {
                    this.projectile.levelUpDegat();
                    powerUp = true;
                }
                break;
            case 3:
                if (!rangeUp) {
                    levelUpRange();
                    rangeUp = true;
                }
                break;
            case 4:
                if (!extra) {
                    this.projectile = new Projectile("Extra bombe", 2, Effect.A_DISTANCE);
                    extra = true;
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid evolution type: " + evolutionType);
        }
    }

    /** Remove evolution. */
    public void removeEvolution(int evolutionType) {
        switch (evolutionType) {
            case 1:
                if (cadenceUp) {
                    levelDownCadence();
                    cadenceUp = false;
                }
                break;
            case 2:
                if (powerUp) {
                    this.projectile.levelDownDegat();
                    powerUp = false;
                }
                break;
            case 3:
                if (rangeUp) {
                    levelDownRange();
                    rangeUp = false;
                }
                break;
            case 4:
                if (extra) {
                    this.projectile = new Projectile("Bombe", 2, Effect.A_DISTANCE);
                    extra = false;
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid evolution type: " + evolutionType);
        }
    }
}