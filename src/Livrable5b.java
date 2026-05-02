
import ballon.Ballon;
import ballon.EasyBallon;
import ballon.HaramBallon;
import ballon.MidBallon;
import board.Board;
import board.VarianteBoard;
import board.Way;
import cell.Cell;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import joueur.Joueur;
import tower.BombTower;
import tower.DENA;
import tower.FreezesTower;
import tower.Gorilla;
import tower.MonkeyElite;
import tower.MonkeyTower;
import tower.SlowTower;
import tower.Tour;
import tower.TurretTower;

/** Livrable 5b. */
public class Livrable5b {

    /** Creates a random balloon. */
    private static Ballon randomBallon(Way way, Random r) {
        int type = r.nextInt(3);
        if (type == 0) {
            return new EasyBallon(way);
        }
        if (type == 1) {
            return new MidBallon(way);
        }
        return new HaramBallon(way);
    }

    /** Returns the tower at a position. */
    private static Tour towerAt(HashMap<Cell, Tour> tours, int x, int y) {
        for (Map.Entry<Cell, Tour> e : tours.entrySet()) {
            Cell c = e.getKey();
            if (c.getIndex1() == x && c.getIndex2() == y) {
                return e.getValue();
            }
        }
        return null;
    }

    /** Checks if there is a tower at a position. */
    private static boolean hasTowerAt(HashMap<Cell, Tour> tours, int x, int y) {
        return towerAt(tours, x, y) != null;
    }

    private static void printBoard(Board board) {
        System.out.println(board);
    }

    /** Reads an integer from input. */
    private static int askInt(Scanner sc, String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print(msg);
        }
        return sc.nextInt();
    }

    /** Creates a tower. */
    private static Tour createTower(int type, Cell c) {
        if (type == 1) {
            return new MonkeyTower(c);
        }
        if (type == 2) {
            return new TurretTower(c);
        }
        if (type == 3) {
            return new MonkeyElite(c);
        }
        if (type == 4) {
            return new Gorilla(c);
        }
        if (type == 5) {
            return new BombTower(c);
        }
        if (type == 6) {
            return new FreezesTower(c);
        }
        if (type == 7) {
            return new SlowTower(c);
        }
        if (type == 8) {
            return new DENA(c);
        }
        return null;
    }

    /** Returns tower price. */
    private static int towerCost(int type) {
        if (type == 1) {
            return 200;
        }
        if (type == 2) {
            return 350;
        }
        if (type == 3) {
            return 500;
        }
        if (type == 4) {
            return 1200;
        }
        if (type == 5) {
            return 600;
        }
        if (type == 6) {
            return 400;
        }
        if (type == 7) {
            return 500;
        }
        if (type == 8) {
            return 400;
        }
        return -1;
    }

    /** Returns evolution price. */
    private static int evolutionCost(Tour t, int evo) {
        if (t instanceof MonkeyTower) {
            if (evo == 1)
                return 150;
            if (evo == 2)
                return 250;
            if (evo == 3)
                return 100;
        }
        if (t instanceof TurretTower) {
            if (evo == 1)
                return 200;
            if (evo == 2)
                return 150;
        }
        if (t instanceof MonkeyElite) {
            if (evo == 1)
                return 200;
            if (evo == 2)
                return 300;
        }
        if (t instanceof Gorilla) {
            if (evo == 1)
                return 1000;
            if (evo == 2)
                return 600;
            if (evo == 3)
                return 400;
        }
        if (t instanceof BombTower) {
            if (evo == 1)
                return 300;
            if (evo == 2)
                return 200;
            if (evo == 3)
                return 250;
            if (evo == 4)
                return 400;
        }
        if (t instanceof DENA) {
            if (evo == 1)
                return 200;
            if (evo == 2)
                return 300;
            if (evo == 3)
                return 400;
        }
        return -1;
    }

    /** Applies an evolution. */
    private static boolean evolveTower(Tour t, int evo) {
        try {
            if (t instanceof MonkeyTower) {
                ((MonkeyTower) t).applyEvolution(evo);
                return true;
            }
            if (t instanceof TurretTower) {
                ((TurretTower) t).applyEvolution(evo);
                return true;
            }
            if (t instanceof MonkeyElite) {
                ((MonkeyElite) t).applyEvolution(evo);
                return true;
            }
            if (t instanceof Gorilla) {
                ((Gorilla) t).applyEvolution(evo);
                return true;
            }
            if (t instanceof BombTower) {
                ((BombTower) t).applyEvolution(evo);
                return true;
            }
            if (t instanceof DENA) {
                ((DENA) t).applyEvolution(evo);
                return true;
            }
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    /** Returns towers as a list. */
    private static List<Tour> towerList(Joueur joueur) {
        return new ArrayList<>(joueur.getTours().values());
    }

    /** Displays towers with indices. */
    private static void printTowers(Joueur joueur) {
        List<Tour> tours = towerList(joueur);

        for (int i = 0; i < tours.size(); i++) {
            Tour t = tours.get(i);
            Cell p = t.getPosition();
            System.out.println(i + " : " + t.getClass().getSimpleName()
                    + " (" + p.getIndex1() + "," + p.getIndex2() + ")");
        }
    }

    /** Preparation phase. */
    private static void preparationPhase(Scanner sc, Joueur joueur, VarianteBoard board, List<Way> ways) {
        boolean done = false;

        while (!done) {
            System.out.println();
            System.out.println("Joueur : " + joueur);
            printBoard(board);
            System.out.println("1 acheter");
            System.out.println("2 evoluer");
            System.out.println("3 vendre");
            System.out.println("4 lancer la manche");

            int choice = askInt(sc, "> ");

            if (choice == 1) {
                System.out.println("1 MonkeyTower (200)");
                System.out.println("2 TurretTower (350)");
                System.out.println("3 MonkeyElite (500)");
                System.out.println("4 Gorilla (1200)");
                System.out.println("5 BombTower (600)");
                System.out.println("6 FreezesTower (400)");
                System.out.println("7 SlowTower (500)");
                System.out.println("8 DENA (400)");

                int type = askInt(sc, "type: ");
                int cost = towerCost(type);

                if (cost < 0) {
                    System.out.println("type invalide");
                    continue;
                }

                int x = askInt(sc, "x: ");
                int y = askInt(sc, "y: ");

                if (!board.inBoard(x, y)) {
                    System.out.println("case hors plateau");
                    continue;
                }

                Cell c = board.getCell(x, y);

                if (hasTowerAt(joueur.getTours(), x, y)) {
                    System.out.println("case deja occupee");
                    continue;
                }

                Tour t = createTower(type, c);
                if (t == null) {
                    System.out.println("tour invalide");
                    continue;
                }

                if (!joueur.buyTower(t)) {
                    System.out.println("credit insuffisant");
                    continue;
                }

                board.placeTowerCell(t);
                System.out.println("tour achetee");
            } else if (choice == 2) {
                List<Tour> tours = towerList(joueur);

                if (tours.isEmpty()) {
                    System.out.println("aucune tour");
                    continue;
                }

                printTowers(joueur);
                int idx = askInt(sc, "index tour: ");

                if (idx < 0 || idx >= tours.size()) {
                    System.out.println("index invalide");
                    continue;
                }

                Tour t = tours.get(idx);
                System.out.println("evolution 1/2/3/4");
                int evo = askInt(sc, "choix: ");
                int cost = evolutionCost(t, evo);

                if (cost < 0) {
                    System.out.println("evolution impossible");
                    continue;
                }

                if (!joueur.removeMoney(cost)) {
                    System.out.println("credit insuffisant");
                    continue;
                }

                if (!evolveTower(t, evo)) {
                    joueur.addMoney(cost);
                    System.out.println("evolution impossible");
                    continue;
                }

                System.out.println("evolution appliquee");
            } else if (choice == 3) {
                List<Tour> tours = towerList(joueur);

                if (tours.isEmpty()) {
                    System.out.println("aucune tour");
                    continue;
                }

                printTowers(joueur);
                int idx = askInt(sc, "index tour: ");

                if (idx < 0 || idx >= tours.size()) {
                    System.out.println("index invalide");
                    continue;
                }

                Tour t = tours.get(idx);
                joueur.sellTower(t);
                System.out.println("tour vendue");
            } else if (choice == 4) {
                done = true;
            } else {
                System.out.println("choix invalide");
            }
        }
    }

    /** Main program. */
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("usage: java -cp classes Livrable5b <width> <height> <nbChemins>");
            return;
        }

        int largeur = Integer.parseInt(args[0]);
        int hauteur = Integer.parseInt(args[1]);

        Random r = new Random();
        Scanner sc = new Scanner(System.in);
        VarianteBoard board = new VarianteBoard(largeur, hauteur);
        List<Way> ways = board.getWays();
        Joueur joueur = new Joueur();

        for (int manche = 1; manche <= 10 && !joueur.isDead(); manche++) {
            System.out.println();
            System.out.println("========== MANCHE " + manche + " ==========");
            

            preparationPhase(sc, joueur, board, ways);
            board.changeLevel();
            ways = board.getWays();

            List<Ballon> ballons = new ArrayList<>();
            for (Way w : ways) {
                Ballon b = randomBallon(w, r);
                b.setSpeed(1000 + r.nextInt(2001));
                ballons.add(b);
            }

            long t = 0;
            long dt = 100;

            Map<Ballon, Boolean> previousFrozen = new HashMap<>();
            for (Ballon b : ballons) {
                previousFrozen.put(b, false);
            }

            while (!ballons.isEmpty() && !joueur.isDead()) {
                if (joueur.isDead()) break;
                for (Ballon b : ballons) {
                    boolean wasFrozen = previousFrozen.getOrDefault(b, false);
                    if (wasFrozen && !b.isFrozen(t)) {
                        System.out.println(t + " balloon restarted");
                    }
                }

                List<Integer> lifeBefore = new ArrayList<>();
                List<Boolean> frozenBefore = new ArrayList<>();
                List<Boolean> slowedBefore = new ArrayList<>();

                for (Ballon b : ballons) {
                    lifeBefore.add(b.getLife());
                    frozenBefore.add(b.isFrozen(t));
                    slowedBefore.add(b.isSlowed(t));
                }

                for (Tour tour : joueur.getTours().values()) {
                    tour.act(t, ballons);
                }

                for (int i = 0; i < ballons.size(); i++) {
                    Ballon b = ballons.get(i);

                    if (b.getLife() < lifeBefore.get(i)) {
                        System.out.println(t + " balloon touched");
                    }

                    if (!frozenBefore.get(i) && b.isFrozen(t)) {
                        System.out.println(t + " balloon stopped");
                    }

                    if (!slowedBefore.get(i) && b.isSlowed(t)) {
                        System.out.println(t + " balloon slowed");
                    }
                }

                for (Iterator<Ballon> it = ballons.iterator(); it.hasNext();) {
                    Ballon b = it.next();

                    if (b.canMove(t)) {
                        b.move(t);
                    }

                    if (b.isDead()) {
                        System.out.println(t + " balloon destroyed");
                        joueur.addMoney(10);
                        it.remove();
                        previousFrozen.remove(b);
                        continue;
                    }

                    if (b.isFinished()) {
                        System.out.println(t + " balloon exits");
                        joueur.loseLife(1);
                        it.remove();
                        previousFrozen.remove(b);
                        if (joueur.isDead()) {
                            ballons.clear();
                            break;
                        }
                        continue;
                    }
                }

                previousFrozen.clear();
                for (Ballon b : ballons) {
                    previousFrozen.put(b, b.isFrozen(t));
                }

                t += dt;
            }

            System.out.println("Fin manche " + manche + " : " + joueur);
        }

        if (joueur.isDead()) {
            System.out.println("Fin du jeu");
        } else {
            System.out.println("Simulation terminee.");
        }
    }
}

