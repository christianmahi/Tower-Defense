package tests.board;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

import board.Way;

import org.junit.jupiter.api.BeforeEach;
import cell.Cell;
import cell.Cellway;

/**
 * Unit tests for the Way class.
 */
public class wayTest {

    private Way w;

    /**
     * Sets up a Way instance before each test.
     */
    @BeforeEach
    public void before() {
        w = new Way(List.of(
            new Cellway(0, 0),
            new Cellway(1, 0),
            new Cellway(2, 0)
        ));
    }

    /**
     * Tests getting the starting cell of the Way.
     */
    @Test
    void testGetDepart() {
        assertEquals(new Cellway(0, 0), w.getDepart());
    }

    /**
     * Tests getting the last cell of the Way.
     */
    @Test
    void testGetArrived() {
        assertEquals(new Cellway(2, 0), w.getArrived());
    }

    /**
     * Tests getting the next cell in the Way.
     */
    @Test
    void testGetNext() {
        Cell next = w.getNext(new Cellway(1, 0));
        assertEquals(new Cellway(2, 0), next);
    }

    /**
     * Tests if a cell is contained in the Way.
     */
    @Test
    void testContient() {
        assertTrue(w.contains(new Cellway(1, 0)));
        assertFalse(w.contains(new Cellway(5, 5)));
    }

    /**
     * Tests getting the length of the Way.
     */
    @Test
    void testLongueur() {
        assertEquals(3, w.longueur());
    }
}
