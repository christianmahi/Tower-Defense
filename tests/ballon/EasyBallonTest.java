package tests.ballon;

import org.junit.jupiter.api.Test;

import ballon.EasyBallon;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import board.*;
import cell.*;

public class EasyBallonTest {
    @Test
    void testInitialState() {
        Way way = new Way(Arrays.asList(new Cell(0,0)));
        EasyBallon b = new EasyBallon(way);
       
        assertEquals(2000, b.getSpeed()); 
    }
    @Test
    void testMoveAlongWay() {
        Way way = new Way(Arrays.asList(new Cell(0,0), new Cell(1,0)));
        EasyBallon b = new EasyBallon(way);
        
        Cell depart = way.getDepart(); 
        assertEquals(depart, b.getPosition());
        b.move(2000);
        assertEquals(new Cell(1,0), b.getPosition());
    }
    @Test
    void testLifeAndDeath() {
        Way way = new Way(Arrays.asList(new Cell(0,0)));
        EasyBallon b = new EasyBallon(way);
        b.removeLive();
        assertTrue(b.isDead());
    }
}