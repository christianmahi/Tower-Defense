package tests.cell;

import org.junit.jupiter.api.Test;

import cell.Cell;

import static org.junit.jupiter.api.Assertions.*;

public class CellTest {

    @Test
    void testGetters() {
        Cell cell = new Cell(3, 4);
        assertEquals(3, cell.getIndex1(), "L'index X doit être 3.");
        assertEquals(4, cell.getIndex2(), "L'index Y doit être 4.");
    }

    @Test
    void testEqualsAndHashCode() {
        Cell c1 = new Cell(2, 2);
        Cell c2 = new Cell(2, 2);
        Cell c3 = new Cell(3, 2);

        assertEquals(c1, c2, "Deux cellules avec les mêmes coordonnées doivent être égales.");
        assertNotEquals(c1, c3, "Des cellules avec des coordonnées différentes ne sont pas égales.");
        assertEquals(c1.hashCode(), c2.hashCode(), "Le hashcode doit être identique pour des cellules égales.");
    }

    @Test
    void testToString() {
        Cell cell = new Cell(0, 0);
        assertEquals("|.|", cell.toString(), "L'affichage d'une cellule classique doit être |.|");
    }
}