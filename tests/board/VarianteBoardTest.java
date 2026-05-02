package tests.board;

import org.junit.jupiter.api.Test;

import board.VarianteBoard;

import static org.junit.jupiter.api.Assertions.*;

public class VarianteBoardTest {

    @Test
    void testLevelUpAndWays() {
        VarianteBoard board = new VarianteBoard(10, 10);
        
        assertEquals(1, board.getLevel());
        assertFalse(board.getWays().isEmpty(), "Le plateau doit générer des chemins au niveau 1.");
        
        int waysCountLevel1 = board.getWays().size();
        
        board.changeLevel();
        assertEquals(2, board.getLevel());
        assertTrue(board.getWays().size() > waysCountLevel1, "Le nombre de chemins doit augmenter avec le niveau.");
    }
}