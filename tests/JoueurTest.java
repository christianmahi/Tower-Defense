
package tests;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import joueur.Joueur;
import cell.Cell;
import tower.Tour;
import tower.Projectile;

import java.util.List;

/**
 * Tests for the class  Joueur
 */
public class JoueurTest {

    private Joueur joueur;

   
    private static class DummyTower extends Tour {
        public DummyTower(Cell position, int cost) {
            super(position, cost, 100, 1000, null);
        }

        @Override
        public void act(long t, List<ballon.Ballon> ballons) {
          
        }
    }

    @BeforeEach
    void setUp() {
        joueur = new Joueur();
    }

    @Test
    void testInitialValues() {
        assertEquals(2500, joueur.getMoney());
        assertEquals(20, joueur.getVie());
        assertTrue(joueur.getTours().isEmpty());
    }

    @Test
    void testAddMoney() {
        joueur.addMoney(500);
        assertEquals(3000, joueur.getMoney());

        joueur.addMoney(-100); 
        assertEquals(3000, joueur.getMoney());
    }

    @Test
    void testRemoveMoney() {
        assertTrue(joueur.removeMoney(500));
        assertEquals(2000, joueur.getMoney());

        assertFalse(joueur.removeMoney(3000)); 
        assertFalse(joueur.removeMoney(-100)); 
    }

    @Test
    void testLoseLife() {
        joueur.loseLife(5);
        assertEquals(15, joueur.getVie());

        joueur.loseLife(20); 
        assertEquals(0, joueur.getVie());
    }

    @Test
    void testIsDead() {
        assertFalse(joueur.isDead());

        joueur.loseLife(20);
        assertTrue(joueur.isDead());
    }

    @Test
    void testBuyTower() {
        Cell c = new Cell(0, 0);
        Tour t = new DummyTower(c, 100);

        boolean result = joueur.buyTower(t);

        assertTrue(result);
        assertEquals(2400, joueur.getMoney());
        assertTrue(joueur.hasTowerAt(0, 0));
    }

    @Test
    void testBuyTowerFailsIfOccupied() {
        Cell c = new Cell(0, 0);
        Tour t1 = new DummyTower(c, 100);
        Tour t2 = new DummyTower(c, 100);

        joueur.buyTower(t1);
        assertFalse(joueur.buyTower(t2)); 
    }

    @Test
    void testBuyTowerFailsIfNoMoney() {
        Cell c = new Cell(0, 0);
        Tour t = new DummyTower(c, 10000);

        assertFalse(joueur.buyTower(t));
    }

    @Test
    void testGetTowerAt() {
        Cell c = new Cell(1, 2);
        Tour t = new DummyTower(c, 100);

        joueur.buyTower(t);

        assertNotNull(joueur.getTowerAt(1, 2));
        assertNull(joueur.getTowerAt(0, 0));
    }

    @Test
    void testSellTower() {
        Cell c = new Cell(0, 0);
        Tour t = new DummyTower(c, 100);

        joueur.buyTower(t);
        boolean result = joueur.sellTower(t);

        assertTrue(result);
        assertFalse(joueur.hasTowerAt(0, 0));
        assertEquals(2500, joueur.getMoney()); 
    }

    @Test
    void testSellTowerFails() {
        Cell c = new Cell(0, 0);
        Tour t = new DummyTower(c, 100);

        assertFalse(joueur.sellTower(t)); 
    }

    @Test
    void testToString() {
        String s = joueur.toString();
        assertTrue(s.contains("money="));
        assertTrue(s.contains("vie="));
        assertTrue(s.contains("tours="));
    }
}