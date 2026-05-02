package tests.board;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import board.ClassicalBoard;
import cell.Cell;


public class ClassicalBoardTest {

    private ClassicalBoard board;

    @BeforeEach
    void setup() {
        board = new ClassicalBoard(5, 5);
    }

    @Test
    void testInBoard() {
        assertTrue(board.inBoard(0, 0));
        assertFalse(board.inBoard(5, 5));
    }

    @Test
    void testPutCell() {
        Cell c = new Cell(1, 1);
        board.putCell(1, 1, c);
        assertEquals(c, board.getCell(1, 1));
    }

    @Test
    void testMove() {
        Cell start = board.getCell(1, 1);
        Cell result = board.move(start, 1, 0);
        assertEquals(2, result.getIndex1());
        assertEquals(1, result.getIndex2());
    }

    @Test
    void testWayGeneration() {
        assertNotNull(board.getWay());
        assertTrue(board.getWay().longueur() > 0);
    }
}