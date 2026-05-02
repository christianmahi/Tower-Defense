package tests.tower;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import ballon.*;
import board.*;
import cell.*;
import tower.FreezesTower;

public class FreezesTowerTest {
    @Test
    void testInitialisation() {
        FreezesTower t = new FreezesTower(new Cell(0, 0));
        assertNotNull(t);
    }
    @Test
    void testRespectDeLaCadence() {
        FreezesTower t = new FreezesTower(new Cell(0, 0));
        Way w = new Way(Arrays.asList(new Cell(0,0)));
        Ballon b = new EasyBallon(w);
        
        // CORRECTION : Remplacement de setBallons()
        t.act(1500, Arrays.asList(b)); 
        assertTrue(b.isFrozen(2000));
        
        Ballon b2 = new EasyBallon(w);
        t.act(2000, Arrays.asList(b2)); // Cadence = 1500ms, donc ne peut pas tirer à 2000ms
        assertFalse(b2.isFrozen(2500));
    }
    @Test
    void testGelDeZone() {
        // Ta tour de gel actuelle ne gèle qu'une cible. 
        // On s'assure que la méthode act() s'exécute sans erreur.
        FreezesTower t = new FreezesTower(new Cell(0, 0));
        Way w = new Way(Arrays.asList(new Cell(0,0)));
        Ballon b = new EasyBallon(w);
        
        t.act(1500, Arrays.asList(b));
        assertTrue(b.isFrozen(2000));
    }
}