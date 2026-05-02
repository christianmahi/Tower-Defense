package tests.ballon;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import board.Way;
import cell.Cell;
import ballon.*;
public class BallonTest {

    private Way way;
    private Ballon dummyBallon;

    @BeforeEach
    void setUp() {
        way = new Way(Arrays.asList(new Cell(0, 0), new Cell(1, 0)));
        // Utilisation d'une classe anonyme pour tester la logique abstraite
        dummyBallon = new Ballon(way, 3, 1000) {};
    }

    @Test
    void testRemoveLiveAndIsDead() {
        assertFalse(dummyBallon.isDead());
        dummyBallon.removeLive();
        assertEquals(2, dummyBallon.getLife());
        dummyBallon.removeLive();
        dummyBallon.removeLive();
        assertTrue(dummyBallon.isDead(), "Le ballon doit être mort à 0 PV.");
    }

    @Test
    void testMoveAndFinish() {
        long t = 0;
        dummyBallon.move(t);
        assertEquals(1, dummyBallon.getProgressIndex());
        assertEquals(new Cell(1, 0), dummyBallon.getPosition());
        
        dummyBallon.move(t + 1000);
        assertTrue(dummyBallon.isFinished(), "Le ballon doit avoir terminé son chemin.");
    }

    @Test
    void testStatusEffects() {
        dummyBallon.applyFreeze(1000, 2000);
        assertTrue(dummyBallon.isFrozen(2500));
        assertFalse(dummyBallon.isFrozen(3500));

        dummyBallon.applySlow(1000, 2000, 2);
        assertTrue(dummyBallon.isSlowed(2500));
        assertEquals(2000, dummyBallon.currentSpeed(2500), "La vitesse doit être multipliée par 2.");
    }
}