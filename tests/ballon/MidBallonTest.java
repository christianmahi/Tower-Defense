package tests.ballon;

import org.junit.jupiter.api.Test;

import ballon.MidBallon;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import board.*;
import cell.*;

public class MidBallonTest {
    @Test
    void testInitialisation() {
        Way way = new Way(Arrays.asList(new Cell(0,0)));
        MidBallon b = new MidBallon(way);
        
        assertEquals(2000, b.getSpeed()); 
    }
    @Test
    void moveTest() {
        Way way = new Way(Arrays.asList(new Cell(0,0), new Cell(1,0)));
        MidBallon b = new MidBallon(way);
        
        Cell depart = way.getDepart(); 
        assertEquals(depart, b.getPosition());
        b.move(2000);
        assertEquals(new Cell(1,0), b.getPosition());
    }
    @Test
    void lifeAndDeathTest() {
        Way way = new Way(Arrays.asList(new Cell(0,0)));
        MidBallon b = new MidBallon(way);
        b.removeLive();
        assertFalse(b.isDead());
        b.removeLive();
        assertTrue(b.isDead());
    }
}