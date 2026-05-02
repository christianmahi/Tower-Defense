package tests.ballon;

import org.junit.jupiter.api.Test;

import ballon.HaramBallon;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import board.*;
import cell.*;

public class HaramBallonTest {
    @Test
    void testInitialisation() {
        Way way = new Way(Arrays.asList(new Cell(0,0)));
        HaramBallon b = new HaramBallon(way);
        
        assertEquals(3000, b.getSpeed()); 
    }
    @Test
    void moveTest() {
        Way way = new Way(Arrays.asList(new Cell(0,0), new Cell(1,0)));
        HaramBallon b = new HaramBallon(way);
        
        Cell depart = way.getDepart(); 
        assertEquals(depart, b.getPosition());
        b.move(3000);
        assertEquals(new Cell(1,0), b.getPosition());
    }
    @Test
    void removeLiveTest() {
        Way way = new Way(Arrays.asList(new Cell(0,0)));
        HaramBallon b = new HaramBallon(way);
        b.removeLive();
        assertEquals(3, b.getLife());
    }
}