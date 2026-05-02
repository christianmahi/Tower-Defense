package tower;

import ballon.Ballon;
import cell.Cell;
import java.util.List;

/**
 * Represents a tower that freezes balloons.
 */

public class FreezesTower extends Tour {
    /**
    * FREEZE_DURATION_MS
    */
    public static final long FREEZE_DURATION_MS = 4000;

    /**
     * Construit une tour de gel.
     * 
     * @param position la position de la tour
     */
    public FreezesTower(Cell position) {
        super(position, 400, 100, 1500, null);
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

        cible.applyFreeze(t, FREEZE_DURATION_MS);
        markShot(t);
    }
}