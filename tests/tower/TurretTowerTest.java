package tests.tower;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import ballon.*;
import board.*;
import cell.*;
import tower.TurretTower;

public class TurretTowerTest {
    @Test
    void testInitialisation() {
        TurretTower t = new TurretTower(new Cell(0, 0));
        assertNotNull(t);
    }
    @Test
    void testTirEtCadence() {
        TurretTower t = new TurretTower(new Cell(0, 0));
        Way w = new Way(Arrays.asList(new Cell(0,0)));
        Ballon b = new EasyBallon(w);
        // CORRECTION : Pas de setBallons()
        t.act(80, Arrays.asList(b));
        assertTrue(b.isDead());
    }
    @Test
    void testEvolutions() {
        TurretTower t = new TurretTower(new Cell(0, 0));
        int initialCadence = t.getCadenceMs();
        t.applyEvolution(1); // Évolution cadence
        assertEquals((int)(initialCadence * 1.25), t.getCadenceMs());
    }
}