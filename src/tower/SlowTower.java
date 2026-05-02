package tower;

import ballon.Ballon;
import cell.Cell;
import java.util.List;

public class SlowTower extends Tour {
    /**
        SLOW_DURATION_MS
     * 
     */
    public static final long SLOW_DURATION_MS = 4000;
     /**
        SLOW_FACTOR
     * 
     */
    public static final int SLOW_FACTOR = 3;

    /**
     * Construit une tour de ralentissement.
     * 
     * @param position la position de la tour
     */
    public SlowTower(Cell position) {
        super(position, 500, 100, 1500,  null);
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

        cible.applySlow(t, SLOW_DURATION_MS, SLOW_FACTOR);
        markShot(t);
    }
}