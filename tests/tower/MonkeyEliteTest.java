package tests.tower;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import board.ClassicalBoard;
import cell.Cell;
import tower.MonkeyElite;
import ballon.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MonkeyEliteTest {

    private ClassicalBoard board;
    private Cell normalCell;
    private List<Ballon> ballons;
    private final Random rand = new Random();

    @BeforeEach
    void setup() {
        board = new ClassicalBoard(5, 5);

        do {
            int x = rand.nextInt(board.getLargeur());
            int y = rand.nextInt(board.getHauteur());
            normalCell = board.getCell(x, y);
        } while (!board.canPlaceTower(normalCell));

        ballons = new ArrayList<>();
        ballons.add(new EasyBallon(board.getWay()));
        ballons.add(new MidBallon(board.getWay()));
        ballons.add(new HaramBallon(board.getWay()));
    }

    @Test
    void testCannotPlaceOnPath() {
        
        Cell depart = board.getWay().getDepart();
        
        Cell caseSurPlateau = board.getCell(depart.getIndex1(), depart.getIndex2());
        
        
        assertFalse(board.canPlaceTower(caseSurPlateau), "Impossible de placer une tour sur un chemin.");
    }

    @Test
    void testActDestroysBallonsAccordingToPower() {
        MonkeyElite tower = new MonkeyElite(normalCell);

        long t = 0;
       
        tower.act(t, ballons);

        boolean reduced = ballons.stream()
                .anyMatch(b -> b.getLife() < b.getResistance());
        assertTrue(reduced, "Au moins un ballon devrait perdre de la vie");
    }

    @Test
    void testApplyEvolution() {
        MonkeyElite tower = new MonkeyElite(normalCell);

        
        int initialPower = tower.getProjectile().getDegat();
        int initialCadence = tower.getCadenceMs();

       
        tower.applyEvolution(1);
        assertEquals((int)(initialCadence * 1.25), tower.getCadenceMs(), "La cadence devrait augmenter de 25%");

       
        tower.applyEvolution(2);
        assertEquals(initialPower + 2, tower.getProjectile().getDegat(), "La puissance devrait augmenter de 2");

       
        assertThrows(IllegalArgumentException.class, () -> tower.applyEvolution(3));
    }
}