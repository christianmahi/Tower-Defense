package tests.tower;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import board.ClassicalBoard;
import board.VarianteBoard;
import cell.Cell;
import tower.MonkeyTower;
import ballon.*;

import java.util.ArrayList;
import java.util.List;

public class MonkeyTowerTest {

    private ClassicalBoard classicalBoard;
    private VarianteBoard varianteBoard;
    private List<Ballon> ballons;

    @BeforeEach
    void setup() {
        classicalBoard = new ClassicalBoard(5, 5);
        varianteBoard = new VarianteBoard(5, 5);

        ballons = new ArrayList<>();
        ballons.add(new EasyBallon(classicalBoard.getWay()));
        ballons.add(new MidBallon(classicalBoard.getWay()));
        ballons.add(new HaramBallon(classicalBoard.getWay()));
    }

    private Cell getRandomFreeCell(ClassicalBoard board) {
        Cell c;
        do {
            int x = (int)(Math.random() * board.getLargeur());
            int y = (int)(Math.random() * board.getHauteur());
            c = board.getCell(x, y);
        } while (!board.canPlaceTower(c));
        return c;
    }

    @Test
    void testCannotPlaceOnPathInClassicalBoard() {
        Cell depart = classicalBoard.getWay().getDepart();
        Cell caseSurPlateau = classicalBoard.getCell(depart.getIndex1(), depart.getIndex2());
        
        assertFalse(classicalBoard.canPlaceTower(caseSurPlateau), "Le plateau classique interdit les tours sur les chemins.");
    }

    @Test
    void testCanPlaceTowerOnNormalCell() {
        MonkeyTower tower = new MonkeyTower(getRandomFreeCell(classicalBoard));
        assertNotNull(tower.getPosition());
    }

    @Test
    void testShootingReducesBallonLife() {
        MonkeyTower tower = new MonkeyTower(getRandomFreeCell(classicalBoard));

        long t = 0;
       
        tower.act(t, ballons);

        boolean reduced = ballons.stream()
                .anyMatch(b -> b.getLife() < b.getResistance());
        assertTrue(reduced, "Au moins un ballon devrait perdre de la vie");
    }

    @Test
    void testApplyEvolution() {
        MonkeyTower tower = new MonkeyTower(getRandomFreeCell(classicalBoard));

       
        int initialPower = tower.getProjectile().getDegat();
        int initialCadence = tower.getCadenceMs();
        int initialRange = tower.getRange();

        tower.applyEvolution(1);
        assertEquals((int)(initialCadence * 1.25), tower.getCadenceMs());

        tower.applyEvolution(2);
        assertEquals(initialPower + 1, tower.getProjectile().getDegat());

        tower.applyEvolution(3);
        assertEquals((int)(initialRange * 1.25), tower.getRange());

       
        assertThrows(IllegalArgumentException.class, () -> tower.applyEvolution(99));
    }
}