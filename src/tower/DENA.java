package tower;

import ballon.Ballon;
import cell.Cell;
import java.util.List;

/**
 * Désiré-Eric-Noah-Alfa DENA tower that can have one exclusive evolution.
 * The tower who represente the co-producteur of this game 
 */
public class DENA extends Tour {

    private int evolution = 0;

    public static final long SLOW_DURATION_MS = 3000;
    public static final int SLOW_FACTOR = 2;
    public static final long FREEZE_DURATION_MS = 3000;

    /**
     * Constructs a new DENA tower at the given position.
     * @param position the cell where the tower is placed
     */
    public DENA(Cell position) {
        super(position, 3000, 100000, 1200, new Projectile("Flechette", 1, Effect.IMMEDIAT));
    }

    /**
     * Applies a single evolution to the tower.
     * @param type the type of evolution (1 = slow dart, 2 = freeze bomb, 3 = explosive dart)
     */
    public void applyEvolution(int type) {
        evolution = type;

        switch (type) {
            case 1:
                projectile = new Projectile("Flechette slow", 1, Effect.IMMEDIAT);
                break;
            case 2:
                projectile = new Projectile("Freeze bomb", 2, Effect.A_DISTANCE);
                break;
            case 3:
                projectile = new Projectile("Explosive dart", 4, Effect.A_DISTANCE);
                break;
            default:
                projectile = new Projectile("Flechette", 1, Effect.IMMEDIAT);
                evolution = 0;
        }
    }

    /**
     * Removes any active evolution, reverting to default projectile.
     */
    public void removeEvolution() {
        projectile = new Projectile("Flechette", 1, Effect.IMMEDIAT);
        evolution = 0;
    }

    /**
     * Performs the tower's action at time t on the list of balloons.
     * @param t current time
     * @param ballons list of active balloons
     */
    @Override
    public void act(long t, List<Ballon> ballons) {
        if (!canShoot(t)) return;

        Ballon target = chooseTarget(ballons);
        if (target == null) return;

        for (int i = 0; i < projectile.getDegat(); i++) {
            target.removeLive();
            if (target.isDead()) break;
        }

        if (evolution == 1 && !target.isDead()) {
            target.applySlow(t, SLOW_DURATION_MS, SLOW_FACTOR);
        }

        if (evolution == 2 && !target.isDead()) {
            target.applyFreeze(t, FREEZE_DURATION_MS);
        }

        if (evolution == 3) {
            for (Ballon b : ballons) {
                if (b == null || b.isDead() || b.isFinished()) continue;

                int dist = Math.abs(b.getPosition().getIndex1() - target.getPosition().getIndex1())
                         + Math.abs(b.getPosition().getIndex2() - target.getPosition().getIndex2());

                if (dist <= 1) {
                    b.removeLive();
                }
            }
        }

        markShot(t);
    }
}