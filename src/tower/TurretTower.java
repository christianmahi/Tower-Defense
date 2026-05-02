package tower;

import ballon.Ballon;
import cell.Cell;
import java.util.List;

/**
 * Represents a Turret Tower that shoots needles at balloons.
 */
public class TurretTower extends Tour {

    boolean cadenceUp = false;
    boolean rangeUp = false;

    /**
     * Constructs a Turret Tower.
     * @param position The grid cell where the tower is placed.
     */
    public TurretTower(Cell position) {
        super(position, 350, 80, 1200, new Projectile("Turret that sends needles", 1, Effect.IMMEDIAT));
    }

    /**
     * Executes the tower's action logic against the list of balloons.
     * @param t        The current game time.
     * @param ballons  The list of active balloons on the map.
     */
    @Override
    public void act(long t, List<Ballon> ballons) {
        if (!canShoot(t))
            return;
            
        Ballon target = chooseTarget(ballons);
        if (target == null)
            return;

        target.removeLive();
        markShot(t);
    }



    /**
     * Increases the delay between shots.
     */
    public void levelUpCadence() { 
        cadenceMs = (int)(cadenceMs * 1.25); 
    }

    /**
     * Increases the attack range of the tower.
     */
    public void levelUpRange() { 
        range = (int)(range * 1.25); 
    }

    /**
     * Decreases the delay between shots.
     */
    public void levelDownCadence() { 
        cadenceMs = (int)(cadenceMs * 0.75); 
    }

    /**
     * Decreases the attack range.
     */
    public void levelDownRange() { 
        range = (int)(range * 0.75); 
    }

    /**
     * Applies an upgrade.
     * @param evolutionType type of upgrade
     */
    public void applyEvolution(int evolutionType) {
        switch (evolutionType) {
            case 1: 
                if (!cadenceUp) { 
                    levelUpCadence(); 
                    cadenceUp = true; 
                } 
                break;
            case 2: 
                if (!rangeUp) { 
                    levelUpRange(); 
                    rangeUp = true; 
                } 
                break;
            default: 
                throw new IllegalArgumentException("Invalid evolution type: " + evolutionType);
        }
    }

    /**
     * Reverts a specific upgrade from the tower.
     * @param evolutionType The ID of the evolution to remove.
     */
    public void removeEvolution(int evolutionType) {
        switch (evolutionType) {
            case 1: 
                if (cadenceUp) { 
                    levelDownCadence(); 
                    cadenceUp = false; 
                } 
                break;
            case 2: 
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