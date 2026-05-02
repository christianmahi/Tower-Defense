package tests.tower;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import ballon.*;
import board.*;
import cell.*;
import tower.BombTower;
import tower.Effect;

public class BombTowerTest {

    @Test
    void testDegatsDeZoneAoE() {
        BombTower bombTower = new BombTower(new Cell(0, 1)); 
        
       
        Way way = new Way(Arrays.asList(new Cell(0, 0), new Cell(1, 0), new Cell(5, 5)));
        
        Ballon ciblePrincipale = new HaramBallon(way); 
        Ballon ballonProche = new HaramBallon(way);    
        
        Ballon ballonEloigne = new HaramBallon(way);
        ballonEloigne.move(3000); 
        ballonEloigne.move(6000); 

        List<Ballon> ballons = Arrays.asList(ciblePrincipale, ballonProche, ballonEloigne);
        
       
        bombTower.act(1800, ballons);

        
        assertEquals(2, ciblePrincipale.getLife(), "La cible principale devrait subir 2 dégâts.");
        assertEquals(2, ballonProche.getLife(), "Le ballon sur la même case devrait subir les 2 dégâts de l'explosion (AoE).");
        assertEquals(4, ballonEloigne.getLife(), "Le ballon éloigné en (5,5) ne devrait subir aucun dégât.");
    }

    @Test
    void testEvolutionExtraBombe() {
        BombTower bombTower = new BombTower(new Cell(0, 0));
        
        
        bombTower.applyEvolution(4);
        
        
        assertEquals(2, bombTower.getProjectile().getDegat(), "Les dégâts de l'Extra bombe sont de 2.");
        assertEquals(Effect.A_DISTANCE, bombTower.getProjectile().getTypeEffet(), "L'effet de l'Extra bombe doit bien rester A_DISTANCE.");
    }
}