package tower;

import ballon.Ballon;
import cell.Cell;
import java.util.List;

/** Monkey tower. */
public class MonkeyTower extends Tour {

    boolean cadenceUp = false;
    boolean powerUp = false;
    boolean rangeUp = false;

    /** Build a monkey tower. */
    public MonkeyTower(Cell position) {
        super(position, 200, 100, 1000, new Projectile("Flechette", 1, Effect.IMMEDIAT));
    }

    /** Increase cadence. */
    public void levelUpCadence() {
        cadenceMs = (int) (cadenceMs * 1.25);
    }

    /** Increase range. */
    public void levelUpRange() {
        range = (int) (range * 1.25);
    }

    /** Decrease cadence. */
    public void levelDownCadence() {
        cadenceMs = (int) (cadenceMs * 0.75);
    }

    /** Decrease range. */
    public void levelDownRange() {
        range = (int) (range * 0.75);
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
            default:
                throw new IllegalArgumentException("Invalid evolution type: " + evolutionType);
        }
    }

    /** Act at time t. */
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
}