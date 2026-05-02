package tower;

import ballon.Ballon;
import cell.Cell;
import java.util.List;

/** Elite monkey tower. */
public class MonkeyElite extends Tour {

    boolean cadenceUp = false;
    boolean powerUp = false;

    /** Build an elite monkey tower. */
    public MonkeyElite(Cell position) {
        super(position, 500, 100000000, 2000, new Projectile("Flechette tres pointue", 4, Effect.IMMEDIAT));
    }

    /** Increase cadence. */
    public void levelUpCadence() {
        cadenceMs = (int) (cadenceMs * 1.25);
    }

    /** Decrease cadence. */
    public void levelDownCadence() {
        cadenceMs = (int) (cadenceMs * 0.75);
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
            default:
                throw new IllegalArgumentException("Invalid evolution type: " + evolutionType);
        }
    }

    /** Remove evolution. */
    public void removeEvolution(int evolutionType) {
        switch (evolutionType) {
            case 1:
                if (cadenceUp) {
                    levelUpCadence();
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