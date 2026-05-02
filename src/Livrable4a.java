import ballon.*;
import board.*;
import cell.*;
import java.util.*;
import tower.*;

public class Livrable4a {

    private static void usage() {
        System.out.println("usage: java Livrable4a <largeur> <hauteur> <nb_ballons>");
        System.exit(1);
    }

    private static void refreshGridWithTowers(ClassicalBoard board, List<Tour> tours) {
        for (Tour t : tours) {
            Cell pos = t.getPosition();
            Cell rep;
            if (t instanceof MonkeyTower) rep = new MonkeyTCell(pos.getIndex1(), pos.getIndex2());
            else if (t instanceof BombTower) rep = new BombTCell(pos.getIndex1(), pos.getIndex2());
            else if (t instanceof TurretTower) rep = new TurretCell(pos.getIndex1(), pos.getIndex2());
            else if (t instanceof SlowTower) rep = new SlowCell(pos.getIndex1(), pos.getIndex2());
            else if (t instanceof FreezesTower) rep = new FreezeCell(pos.getIndex1(), pos.getIndex2());
            else rep = new TourCell(pos.getIndex1(), pos.getIndex2());
            board.putCell(pos.getIndex1(), pos.getIndex2(), rep);
        }
    }

    public static void main(String[] args) {
        if (args.length < 3) usage();
        
        int largeur = Integer.parseInt(args[0]);
        int hauteur = Integer.parseInt(args[1]);
        int nbBallonsParManche = Integer.parseInt(args[2]);
        
        Random r = new Random();
        ClassicalBoard board = new ClassicalBoard(largeur, hauteur);
        Way way = board.getWay();
        List<Tour> tours = new ArrayList<>();

        
        Class<?>[] types = {MonkeyTower.class, BombTower.class, TurretTower.class, SlowTower.class, FreezesTower.class};
        for (Class<?> type : types) {
            for (int i = 0; i < 2; i++) {
                Cell c;
                do { c = board.getCell(r.nextInt(largeur), r.nextInt(hauteur)); } 
                while (!board.canPlaceTower(c));
                
                if (type == MonkeyTower.class) tours.add(new MonkeyTower(c));
                else if (type == BombTower.class) tours.add(new BombTower(c));
                else if (type == TurretTower.class) tours.add(new TurretTower(c));
                else if (type == SlowTower.class) tours.add(new SlowTower(c));
                else if (type == FreezesTower.class) tours.add(new FreezesTower(c));
            }
        }

        refreshGridWithTowers(board, tours);

        
        for (int m = 1; m <= 10; m++) {
            System.out.println("\n=== MANCHE " + m + " ===");
            List<Ballon> ballons = new ArrayList<>();
            
            for (int i = 0; i < nbBallonsParManche; i++) {
                int typeB = r.nextInt(3);
                if (typeB == 0) ballons.add(new EasyBallon(way));
                else if (typeB == 1) ballons.add(new MidBallon(way));
                else ballons.add(new HaramBallon(way));
            }

            long t = 0;
            long dt = 100;

            while (!ballons.isEmpty()) {
                
                if (t == 0) { 
                    for (Tour tour : tours) {
                        if (m <= 5) {
                            
                            try { 
                                if (tour instanceof MonkeyTower) ((MonkeyTower)tour).applyEvolution(r.nextInt(3)+1);
                                else if (tour instanceof TurretTower) ((TurretTower)tour).applyEvolution(r.nextInt(2)+1);
                            } catch(Exception e) {} 
                        } else {
                            try {
                                if (tour instanceof MonkeyTower) ((MonkeyTower)tour).removeEvolution(r.nextInt(3)+1);
                                else if (tour instanceof TurretTower) ((TurretTower)tour).removeEvolution(r.nextInt(2)+1);
                            } catch(Exception e) {}
                        }
                    }
                    System.out.println("Évolutions mises à jour pour la manche " + m);
                    System.out.println(board);
                }

                
                Iterator<Ballon> it = ballons.iterator();
                while(it.hasNext()){
                    Ballon b = it.next();
                    if(b.canMove(t)) b.move(t);
                    if(b.isDead()){ System.out.println(t + "ms: ballon détruit"); it.remove(); }
                    else if(b.isFinished()){ System.out.println(t + "ms: ballon sort"); it.remove(); }
                }
                t += dt;
                if(t > 100000) break; // Sécurité
            }
        }
    }
}