package tests.tower;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import ballon.*;
import board.*;
import cell.*;
import tower.SlowTower;

public class SlowTowerTest {

    @Test
    void testApplicationRalentissement() {
        SlowTower slowTower = new SlowTower(new Cell(0, 0));
        Way way = new Way(Arrays.asList(new Cell(0, 0)));
        
        Ballon b = new EasyBallon(way); 
        
        
        slowTower.act(1500, Arrays.asList(b));
        
        
        assertTrue(b.isSlowed(2000), "Le ballon devrait être ralenti.");
        
        
        int vitesseAttendue = 2000 * SlowTower.SLOW_FACTOR;
        assertEquals(vitesseAttendue, b.currentSpeed(2000), "La vitesse du ballon devrait être multipliée par le facteur de ralentissement.");
        
        
        assertFalse(b.isSlowed(6000), "Le ralentissement devrait être dissipé après 4000ms.");
        assertEquals(2000, b.currentSpeed(6000), "La vitesse doit redevenir normale (2000).");
    }
}