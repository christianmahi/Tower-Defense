package tests.tower;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import ballon.*;
import board.*;
import cell.*;
import tower.Gorilla;

public class GorillaTest {

    @Test
    void testActInfligeDegatsMultiples() {
        Gorilla gorilla = new Gorilla(new Cell(0, 0));
        Way way = new Way(Arrays.asList(new Cell(0, 0)));
        
        Ballon b = new HaramBallon(way); 
        
        
        gorilla.act(300, Arrays.asList(b));
        
        
        assertEquals(2, b.getLife(), "Le HaramBallon aurait dû perdre 2 PV.");
    }

    @Test
    void testEvolutionsGorilla() {
        Gorilla gorilla = new Gorilla(new Cell(0, 0));
        
        int initialCadence = gorilla.getCadenceMs();
        int initialDegat = gorilla.getProjectile().getDegat();
        int initialRange = gorilla.getRange();

        
        gorilla.applyEvolution(1);
        assertEquals(initialCadence * 3, gorilla.getCadenceMs());

        
        gorilla.applyEvolution(2);
        assertEquals(initialDegat + 2, gorilla.getProjectile().getDegat());

        
        gorilla.applyEvolution(3);
        assertEquals((int)(initialRange * 1.50), gorilla.getRange());
    }
}