package tower;

import ballon.Ballon;
import cell.Cell;
import java.util.List;

/**
 * Represents a Gorilla tower.
 */
public class Gorilla extends Tour {

    boolean cadenceUp = false;
    boolean powerUp = false;
    boolean rangeUp = false;

    /**
     * Constructs Gorilla Tower.
     * 
     * @param position la position de la tour
     */
    public Gorilla(Cell position) {
        super(position, 1200, 200, 300, new Projectile(" fleche pointu",2,Effect.IMMEDIAT));
    }

    /**
     * Fait agir la tour sur les ballons.
     * 
     * @param t       le temps actuel
     * @param ballons la liste des ballons
     */
    @Override
    public void act(long t, List<Ballon> ballons) {
        if (!canShoot(t))
            return;
        Ballon cible = chooseTarget(ballons);
        if (cible == null)
            return;

        for (int i = 0; i < this.projectile.getDegat(); i++) {
            cible.removeLive();
            if (cible.isDead())
                break;
        }
        markShot(t);
    }

    /** Increase cadence. */
    public void levelUpCadence() {
        cadenceMs = (cadenceMs * 3);
    }

    /** Increase range. */
    public void levelUpRange() {
        range = (int) (range * 1.50);
    }

    /** Decrease cadence. */
    public void levelDownCadence() {
        cadenceMs = (cadenceMs /3);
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
            default:
                throw new IllegalArgumentException("Invalid evolution type: " + evolutionType);
        }
    }
}