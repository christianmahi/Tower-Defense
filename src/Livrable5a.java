import ballon.*;
import board.ClassicalBoard;
import board.Way;
import cell.Cell;
import java.util.*;
import joueur.Joueur;
import tower.*;

public class Livrable5a {

    private static Ballon randomBallon(Way way, Random r) {
        int type = r.nextInt(3);
        if (type == 0) return new EasyBallon(way);
        if (type == 1) return new MidBallon(way);
        return new HaramBallon(way);
    }

    private static void printBoard(ClassicalBoard board) {
        System.out.println(board);
    }

    private static int askInt(Scanner sc, String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print(msg);
        }
        return sc.nextInt();
    }

    private static Tour createTower(int type, Cell c) {
        switch (type) {
            case 1: return new MonkeyTower(c);
            case 2: return new TurretTower(c);
            case 3: return new MonkeyElite(c);
            case 4: return new Gorilla(c);
            case 5: return new BombTower(c);
            case 6: return new FreezesTower(c);
            case 7: return new SlowTower(c);
            case 8: return new DENA(c);
        }
        return null;
    }

    private static int evolutionCost(Tour t, int evo) {

        if (t instanceof MonkeyTower) {
            if (evo == 1) return 150;
            if (evo == 2) return 250;
            if (evo == 3) return 100;
        }

        if (t instanceof TurretTower) {
            if (evo == 1) return 200;
            if (evo == 2) return 150;
        }

        if (t instanceof MonkeyElite) {
            if (evo == 1) return 200;
            if (evo == 2) return 300;
        }

        if (t instanceof Gorilla) {
            if (evo == 1) return 1000;
            if (evo == 2) return 600;
            if (evo == 3) return 400;
        }

        if (t instanceof BombTower) {
            if (evo == 1) return 300;
            if (evo == 2) return 200;
            if (evo == 3) return 250;
            if (evo == 4) return 400;
        }

        if (t instanceof DENA) {
            if (evo == 1) return 400;
            if (evo == 2) return 400;
            if (evo == 3) return 400;
        }

        return -1;
    }

    private static boolean evolveTower(Tour t, int evo) {
        try {
            if (t instanceof MonkeyTower) ((MonkeyTower)t).applyEvolution(evo);
            else if (t instanceof TurretTower) ((TurretTower)t).applyEvolution(evo);
            else if (t instanceof MonkeyElite) ((MonkeyElite)t).applyEvolution(evo);
            else if (t instanceof Gorilla) ((Gorilla)t).applyEvolution(evo);
            else if (t instanceof BombTower) ((BombTower)t).applyEvolution(evo);
            else if (t instanceof DENA) ((DENA)t).applyEvolution(evo);
            else return false;

            return true;
        } catch(Exception e) {
            return false;
        }
    }

    private static void printEvolutions(Tour t) {

        if (t instanceof MonkeyTower) {
            System.out.println("1 cadence +25% (150)");
            System.out.println("2 degats +1 (250)");
            System.out.println("3 portee +25% (100)");
        }

        else if (t instanceof TurretTower) {
            System.out.println("1 cadence +25% (200)");
            System.out.println("2 portee +25% (150)");
        }

        else if (t instanceof MonkeyElite) {
            System.out.println("1 degats +2 (200)");
            System.out.println("2 cadence +25% (300)");
        }

        else if (t instanceof Gorilla) {
            System.out.println("1 degats massifs (1000)");
            System.out.println("2 portee +50% (600)");
            System.out.println("3 cadence +25% (400)");
        }

        else if (t instanceof BombTower) {
            System.out.println("1 rayon explosion + (300)");
            System.out.println("2 degats + (200)");
            System.out.println("3 cadence + (250)");
            System.out.println("4 mega bombe (400)");
        }

        else if (t instanceof DENA) {
            System.out.println("1 freeze plus long (400)");
            System.out.println("2 zone plus grande (400)");
            System.out.println("3 cadence + (400)");
        }

        else {
            System.out.println("pas d evolution");
        }
    }

    private static void printTowers(Joueur joueur) {
        List<Tour> tours = new ArrayList<>(joueur.getTours().values());

        for (int i = 0; i < tours.size(); i++) {
            Tour t = tours.get(i);
            Cell p = t.getPosition();

            System.out.println(i + " : " +
                    t.getClass().getSimpleName() +
                    " (" + p.getIndex1() + "," + p.getIndex2() + ")");
        }
    }

    private static void preparationPhase(Scanner sc, Joueur joueur, ClassicalBoard board) {

        boolean done = false;

        while (!done) {

            System.out.println();
            System.out.println(joueur);
            printBoard(board);

            System.out.println("1 acheter");
            System.out.println("2 evoluer");
            System.out.println("3 vendre");
            System.out.println("4 lancer");

            int choice = askInt(sc, "> ");

            if (choice == 1) {

                System.out.println("1 MonkeyTower (200)");
                System.out.println("2 TurretTower (350)");
                System.out.println("3 MonkeyElite (500)");
                System.out.println("4 Gorilla (1200)");
                System.out.println("5 BombTower (600)");
                System.out.println("6 FreezesTower (400)");
                System.out.println("7 SlowTower (500)");
                System.out.println("8 DENA (3000)");

                int type = askInt(sc, "type: ");
                int x = askInt(sc, "x: ");
                int y = askInt(sc, "y: ");

                if (!board.inBoard(x, y)) {
                    System.out.println("hors plateau");
                    continue;
                }

                Cell c = board.getCell(x, y);

                if (!board.canPlaceTower(c)) {
                    System.out.println("case occupée");
                    continue;
                }

                Tour t = createTower(type, c);

                if (t == null) {
                    System.out.println("type invalide");
                    continue;
                }

                if (!joueur.buyTower(t)) {
                    System.out.println("argent insuffisant");
                    continue;
                }

                board.placeTowerCell(t);
                System.out.println("tour achetée");
            }

            else if (choice == 2) {

                List<Tour> tours =
                        new ArrayList<>(joueur.getTours().values());

                if (tours.isEmpty()) {
                    System.out.println("aucune tour");
                    continue;
                }

                printTowers(joueur);

                int idx = askInt(sc, "index: ");

                if (idx < 0 || idx >= tours.size()) {
                    System.out.println("invalide");
                    continue;
                }

                Tour t = tours.get(idx);

                printEvolutions(t);

                int evo = askInt(sc, "choix: ");
                int cost = evolutionCost(t, evo);

                if (cost < 0) {
                    System.out.println("evolution impossible");
                    continue;
                }

                if (!joueur.removeMoney(cost)) {
                    System.out.println("argent insuffisant");
                    continue;
                }

                if (!evolveTower(t, evo)) {
                    joueur.addMoney(cost);
                    System.out.println("erreur evolution");
                    continue;
                }

                System.out.println("evolution appliquee");
            }

            else if (choice == 3) {

                List<Tour> tours =
                        new ArrayList<>(joueur.getTours().values());

                if (tours.isEmpty()) {
                    System.out.println("aucune tour");
                    continue;
                }

                printTowers(joueur);

                int idx = askInt(sc, "index: ");

                if (idx < 0 || idx >= tours.size()) {
                    System.out.println("invalide");
                    continue;
                }

                Tour t = tours.get(idx);

                joueur.sellTower(t);
                board.removeTowerCell(t.getPosition());

                System.out.println("tour vendue");
            }

            else if (choice == 4) {
                done = true;
            }
        }
    }

    public static void main(String[] args) {

        int largeur = Integer.parseInt(args[0]);
        int hauteur = Integer.parseInt(args[1]);

        ClassicalBoard board = new ClassicalBoard(largeur, hauteur);
        Way way = board.getWay();
        Joueur joueur = new Joueur();

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int manche = 1;
        int nbBallons = 5;

        while (!joueur.isDead()) {

            System.out.println();
            System.out.println("===== MANCHE " + manche + " =====");
            System.out.println("nombre de ballons " + nbBallons);
        
            preparationPhase(sc, joueur, board);

            List<Ballon> ballons = new ArrayList<>();

            for (int i = 0; i < nbBallons; i++) {
                Ballon b = randomBallon(way, r);
                ballons.add(b);
            }

            long t = 0;
            long dt = 100;

            while (!ballons.isEmpty() && !joueur.isDead()) {

                for (Tour tour : joueur.getTours().values()) {
                    tour.act(t, ballons);
                }

                Iterator<Ballon> it = ballons.iterator();

                while (it.hasNext()) {

                    Ballon b = it.next();

                    if (b.canMove(t))
                        b.move(t);

                    if (b.isDead()) {
                        System.out.println(t + " balloon destroyed");
                        joueur.addMoney(20);
                        it.remove();
                    }

                    else if (b.isFinished()) {
                        System.out.println(t + " balloon exits");
                        joueur.loseLife(1);
                        it.remove();
                    }
                }

                t += dt;
            }

            joueur.addMoney(75);
            nbBallons += 2 + r.nextInt(2);
            manche++;
        }

        System.out.println("GAME OVER");
    }
}