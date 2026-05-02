import ballon.Ballon;
import ballon.EasyBallon;
import ballon.HaramBallon;
import ballon.MidBallon;
import board.Board;
import board.ClassicalBoard;
import board.VarianteBoard;
import board.Way;
import cell.Cell;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import joueur.Joueur;
import tower.BombTower;
import tower.FreezesTower;
import tower.Gorilla;
import tower.MonkeyElite;
import tower.MonkeyTower;
import tower.SlowTower;
import tower.Tour;
import tower.TurretTower;

/**
 * Random version of the game.
 * The computer plays with random choices.
 */
public class Livrable6b {

    /** Minimum number of balloons per round. */
    private static final int MIN_BALLOONS = 15;

    /**
     * Creates a random balloon.
     *
     * @param way the path
     * @param r   random generator
     * @return a random balloon
     */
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

    /**
     * Builds straight ways for board b.
     *
     * @param b board
     * @param k number of ways
     * @param r random generator
     * @return list of ways
     */
    private static List<Way> buildStraightWays(Board b, int k, Random r) {
        List<Way> ways = new ArrayList<>();
        List<Integer> usedRows = new ArrayList<>();
        List<Integer> usedCols = new ArrayList<>();
        int guard = 0;

        while (ways.size() < k && guard < 10000) {
            guard++;

            boolean horizontal = r.nextBoolean();
            List<Cell> cells = new ArrayList<>();

            if (horizontal) {
                int y = r.nextInt(b.getHauteur());
                if (usedRows.contains(y)) {
                    continue;
                }
                usedRows.add(y);

                boolean leftToRight = r.nextBoolean();
                if (leftToRight) {
                    for (int x = 0; x < b.getLargeur(); x++) {
                        cells.add(b.getCell(x, y));
                    }
                } else {
                    for (int x = b.getLargeur() - 1; x >= 0; x--) {
                        cells.add(b.getCell(x, y));
                    }
                }
            } else {
                int x = r.nextInt(b.getLargeur());
                if (usedCols.contains(x)) {
                    continue;
                }
                usedCols.add(x);

                boolean topToBottom = r.nextBoolean();
                if (topToBottom) {
                    for (int y = 0; y < b.getHauteur(); y++) {
                        cells.add(b.getCell(x, y));
                    }
                } else {
                    for (int y = b.getHauteur() - 1; y >= 0; y--) {
                        cells.add(b.getCell(x, y));
                    }
                }
            }

            ways.add(new Way(cells));
        }

        return ways;
    }

    /**
     * Checks if a cell is on a path.
     *
     * @param way the way
     * @param c   the cell
     * @return true if the cell is on the way
     */
    private static boolean isWayCell(Way way, Cell c) {
        for (Cell wc : way.getCases()) {
            if (wc.getIndex1() == c.getIndex1() && wc.getIndex2() == c.getIndex2()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a cell is on one of the ways.
     *
     * @param ways list of ways
     * @param c    the cell
     * @return true if the cell is on one way
     */
    private static boolean isWayCell(List<Way> ways, Cell c) {
        for (Way w : ways) {
            if (isWayCell(w, c)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Prints board a.
     *
     * @param board  board
     * @param way    way
     * @param joueur player
     */
    private static void printBoardA(ClassicalBoard board, Way way, Joueur joueur) {
        for (int y = 0; y < board.getHauteur(); y++) {
            StringBuilder sb = new StringBuilder();

            for (int x = 0; x < board.getLargeur(); x++) {
                Tour t = joueur.getTowerAt(x, y);
                String s;

                if (t instanceof MonkeyTower) {
                    s = "MT";
                } else if (t instanceof BombTower) {
                    s = "BT";
                } else if (t instanceof TurretTower) {
                    s = "TR";
                } else if (t instanceof SlowTower) {
                    s = "S";
                } else if (t instanceof FreezesTower) {
                    s = "F";
                } else if (t instanceof Gorilla) {
                    s = "G";
                } else if (t instanceof MonkeyElite) {
                    s = "ME";
                } else if (isWayCell(way, board.getCell(x, y))) {
                    s = "#";
                } else {
                    s = ".";
                }

                sb.append("|").append(s).append("|");
            }

            System.out.println(sb);
        }
    }

    /**
     * Prints board b.
     *
     * @param board  board
     * @param ways   ways
     * @param joueur player
     */
    private static void printBoardB(Board board, List<Way> ways, Joueur joueur) {
        for (int y = 0; y < board.getHauteur(); y++) {
            StringBuilder sb = new StringBuilder();

            for (int x = 0; x < board.getLargeur(); x++) {
                Tour t = joueur.getTowerAt(x, y);
                String s;

                if (t instanceof MonkeyTower) {
                    s = "MT";
                } else if (t instanceof BombTower) {
                    s = "BT";
                } else if (t instanceof TurretTower) {
                    s = "TR";
                } else if (t instanceof SlowTower) {
                    s = "S";
                } else if (t instanceof FreezesTower) {
                    s = "F";
                } else if (t instanceof Gorilla) {
                    s = "G";
                } else if (t instanceof MonkeyElite) {
                    s = "ME";
                } else if (isWayCell(ways, board.getCell(x, y))) {
                    s = "#";
                } else {
                    s = ".";
                }

                sb.append("|").append(s).append("|");
            }

            System.out.println(sb);
        }
    }

    /**
     * Creates a tower from a type.
     *
     * @param type type id
     * @param c    position
     * @return created tower
     */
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
        return null;
    }

    /**
     * Returns the cost of a tower.
     *
     * @param type type id
     * @return cost
     */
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
        return -1;
    }

    /**
     * Returns the cost of an evolution.
     *
     * @param t   tower
     * @param evo evolution id
     * @return cost or -1
     */
    private static int evolutionCost(Tour t, int evo) {
        if (t instanceof MonkeyTower) {
            if (evo == 1) {
                return 150;
            }
            if (evo == 2) {
                return 250;
            }
            if (evo == 3) {
                return 100;
            }
        }
        if (t instanceof TurretTower) {
            if (evo == 1) {
                return 200;
            }
            if (evo == 2) {
                return 150;
            }
        }
        if (t instanceof MonkeyElite) {
            if (evo == 1) {
                return 200;
            }
            if (evo == 2) {
                return 300;
            }
        }
        if (t instanceof Gorilla) {
            if (evo == 1) {
                return 1000;
            }
            if (evo == 2) {
                return 600;
            }
            if (evo == 3) {
                return 400;
            }
        }
        if (t instanceof BombTower) {
            if (evo == 1) {
                return 300;
            }
            if (evo == 2) {
                return 200;
            }
            if (evo == 3) {
                return 250;
            }
            if (evo == 4) {
                return 400;
            }
        }
        return -1;
    }

    /**
     * Applies an evolution if possible.
     *
     * @param t   tower
     * @param evo evolution id
     * @return true if applied
     */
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
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    /**
     * Finds a free cell on board a.
     *
     * @param board  board
     * @param way    way
     * @param joueur player
     * @param r      random generator
     * @return free cell or null
     */
    private static Cell randomFreeCellA(ClassicalBoard board, Way way, Joueur joueur, Random r) {
        for (int i = 0; i < 1000; i++) {
            int x = r.nextInt(board.getLargeur());
            int y = r.nextInt(board.getHauteur());
            Cell c = board.getCell(x, y);

            if (!isWayCell(way, c) && !joueur.hasTowerAt(x, y)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Finds a free cell on board b.
     *
     * @param board  board
     * @param ways   ways
     * @param joueur player
     * @param r      random generator
     * @return free cell or null
     */
    private static Cell randomFreeCellB(Board board, List<Way> ways, Joueur joueur, Random r) {
        for (int i = 0; i < 1000; i++) {
            int x = r.nextInt(board.getLargeur());
            int y = r.nextInt(board.getHauteur());
            Cell c = board.getCell(x, y);

            if (!isWayCell(ways, c) && !joueur.hasTowerAt(x, y)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Makes a random buy on board a.
     *
     * @param joueur player
     * @param board  board
     * @param way    way
     * @param r      random generator
     */
    private static void randomBuyA(Joueur joueur, ClassicalBoard board, Way way, Random r) {
        List<Integer> possible = new ArrayList<>();

        for (int type = 1; type <= 7; type++) {
            if (towerCost(type) <= joueur.getMoney()) {
                possible.add(type);
            }
        }

        if (possible.isEmpty()) {
            System.out.println("ordinateur : achat impossible");
            return;
        }

        Cell c = randomFreeCellA(board, way, joueur, r);
        if (c == null) {
            System.out.println("ordinateur : aucune case libre");
            return;
        }

        int type = possible.get(r.nextInt(possible.size()));
        Tour t = createTower(type, c);

        if (t != null && joueur.buyTower(t)) {
            System.out.println("ordinateur : achat " + t.getClass().getSimpleName()
                    + " en (" + c.getIndex1() + "," + c.getIndex2() + ")");
        }
    }

    /**
     * Makes a random buy on board b.
     *
     * @param joueur player
     * @param board  board
     * @param ways   ways
     * @param r      random generator
     */
    private static void randomBuyB(Joueur joueur, Board board, List<Way> ways, Random r) {
        List<Integer> possible = new ArrayList<>();

        for (int type = 1; type <= 7; type++) {
            if (towerCost(type) <= joueur.getMoney()) {
                possible.add(type);
            }
        }

        if (possible.isEmpty()) {
            System.out.println("ordinateur : achat impossible");
            return;
        }

        Cell c = randomFreeCellB(board, ways, joueur, r);
        if (c == null) {
            System.out.println("ordinateur : aucune case libre");
            return;
        }

        int type = possible.get(r.nextInt(possible.size()));
        Tour t = createTower(type, c);

        if (t != null && joueur.buyTower(t)) {
            System.out.println("ordinateur : achat " + t.getClass().getSimpleName()
                    + " en (" + c.getIndex1() + "," + c.getIndex2() + ")");
        }
    }

    /**
     * Makes a random evolution.
     *
     * @param joueur player
     * @param r      random generator
     */
    private static void randomEvolution(Joueur joueur, Random r) {
        List<Tour> tours = new ArrayList<>(joueur.getTours().values());

        if (tours.isEmpty()) {
            System.out.println("ordinateur : aucune tour a evoluer");
            return;
        }

        Tour t = tours.get(r.nextInt(tours.size()));

        for (int tries = 0; tries < 8; tries++) {
            int evo = 1 + r.nextInt(4);
            int cost = evolutionCost(t, evo);

            if (cost < 0) {
                continue;
            }

            if (!joueur.removeMoney(cost)) {
                continue;
            }

            if (evolveTower(t, evo)) {
                System.out.println("ordinateur : evolution " + evo + " sur " + t.getClass().getSimpleName());
                return;
            }

            joueur.addMoney(cost);
        }

        System.out.println("ordinateur : evolution impossible");
    }

    /**
     * Makes a random sell.
     *
     * @param joueur player
     * @param r      random generator
     */
    private static void randomSell(Joueur joueur, Random r) {
        List<Tour> tours = new ArrayList<>(joueur.getTours().values());

        if (tours.isEmpty()) {
            System.out.println("ordinateur : aucune tour a vendre");
            return;
        }

        Tour t = tours.get(r.nextInt(tours.size()));
        if (joueur.sellTower(t)) {
            System.out.println("ordinateur : vente " + t.getClass().getSimpleName());
        }
    }

    /**
     * Random preparation phase for board a.
     *
     * @param joueur player
     * @param board  board
     * @param way    way
     * @param r      random generator
     */
    private static void preparationAutoA(Joueur joueur, ClassicalBoard board, Way way, Random r) {
        int nbActions = 1 + r.nextInt(4);

        for (int i = 0; i < nbActions; i++) {
            int choice = r.nextInt(100);

            if (joueur.getTours().isEmpty() || choice < 60) {
                randomBuyA(joueur, board, way, r);
            } else if (choice < 85) {
                randomEvolution(joueur, r);
            } else {
                randomSell(joueur, r);
            }
        }
    }

    /**
     * Random preparation phase for board b.
     *
     * @param joueur player
     * @param board  board
     * @param ways   ways
     * @param r      random generator
     */
    private static void preparationAutoB(Joueur joueur, Board board, List<Way> ways, Random r) {
        int nbActions = 1 + r.nextInt(4);

        for (int i = 0; i < nbActions; i++) {
            int choice = r.nextInt(100);

            if (joueur.getTours().isEmpty() || choice < 60) {
                randomBuyB(joueur, board, ways, r);
            } else if (choice < 85) {
                randomEvolution(joueur, r);
            } else {
                randomSell(joueur, r);
            }
        }
    }

    /**
     * Simulates one round.
     *
     * @param ballons balloons
     * @param joueur  player
     */
    private static void simulateBalloons(List<Ballon> ballons, Joueur joueur) {
        long t = 0;
        long dt = 100;

        Map<Ballon, Boolean> previousFrozen = new HashMap<>();
        for (Ballon b : ballons) {
            previousFrozen.put(b, false);
        }

        while (!ballons.isEmpty() && !joueur.isDead()) {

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
                    continue;
                }
            }

            previousFrozen.clear();
            for (Ballon b : ballons) {
                previousFrozen.put(b, b.isFrozen(t));
            }

            t += dt;
        }
    }

    /**
     * Runs automatic game on board a.
     *
     * @param largeur width
     * @param hauteur height
     */
    public static void runAutoA(int largeur, int hauteur) {
        Random r = new Random();
        ClassicalBoard board = new ClassicalBoard(largeur, hauteur);
        Way way = board.getWay();
        Joueur joueur = new Joueur();

        for (int manche = 1; manche <= 10 && !joueur.isDead(); manche++) {
            System.out.println();
            System.out.println("========== MANCHE " + manche + " ==========");
            System.out.println("Joueur : " + joueur);
            printBoardA(board, way, joueur);

            preparationAutoA(joueur, board, way, r);

            System.out.println("Etat apres choix aleatoires :");
            System.out.println("Joueur : " + joueur);
            printBoardA(board, way, joueur);

            List<Ballon> ballons = new ArrayList<>();
            for (int i = 0; i < MIN_BALLOONS; i++) {
                Ballon b = randomBallon(way, r);
                b.setSpeed(1000 + r.nextInt(2001));
                ballons.add(b);
            }

            simulateBalloons(ballons, joueur);
            System.out.println("Fin manche " + manche + " : " + joueur);
        }

        if (joueur.isDead()) {
            System.out.println("Fin du jeu");
        } else {
            System.out.println("Simulation terminee.");
        }
    }

    /**
     * Runs automatic game on board b.
     *
     * @param largeur   width
     * @param hauteur   height
     * @param nbChemins number of ways
     */
    public static void runAutoB(int largeur, int hauteur, int nbChemins) {
        Random r = new Random();
        VarianteBoard board = new VarianteBoard(largeur, hauteur);
        List<Way> ways = buildStraightWays(board, nbChemins, r);
        Joueur joueur = new Joueur();

        for (int manche = 1; manche <= 10 && !joueur.isDead(); manche++) {
            System.out.println();
            System.out.println("========== MANCHE " + manche + " ==========");
            System.out.println("Joueur : " + joueur);
            printBoardB(board, ways, joueur);

            preparationAutoB(joueur, board, ways, r);

            System.out.println("Etat apres choix aleatoires :");
            System.out.println("Joueur : " + joueur);
            printBoardB(board, ways, joueur);

            List<Ballon> ballons = new ArrayList<>();

            for (Way w : ways) {
                Ballon b = randomBallon(w, r);
                b.setSpeed(1000 + r.nextInt(2001));
                ballons.add(b);
            }

            while (ballons.size() < MIN_BALLOONS) {
                Way w = ways.get(r.nextInt(ways.size()));
                Ballon b = randomBallon(w, r);
                b.setSpeed(1000 + r.nextInt(2001));
                ballons.add(b);
            }

            simulateBalloons(ballons, joueur);
            System.out.println("Fin manche " + manche + " : " + joueur);
        }

        if (joueur.isDead()) {
            System.out.println("Fin du jeu");
        } else {
            System.out.println("Simulation terminee.");
        }
    }

    /**
     * Main method.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("usage:");
            System.out.println("java -cp classes Livrable6b a <width> <height>");
            System.out.println("java -cp classes Livrable6b b <width> <height> <nbChemins>");
            return;
        }

        String mode = args[0];

        if (mode.equalsIgnoreCase("a")) {
            int largeur = Integer.parseInt(args[1]);
            int hauteur = Integer.parseInt(args[2]);
            runAutoA(largeur, hauteur);
        } else if (mode.equalsIgnoreCase("b")) {
            if (args.length != 4) {
                System.out.println("usage: java -cp classes Livrable6b b <width> <height> <nbChemins>");
                return;
            }

            int largeur = Integer.parseInt(args[1]);
            int hauteur = Integer.parseInt(args[2]);
            int nbChemins = Integer.parseInt(args[3]);
            runAutoB(largeur, hauteur, nbChemins);
        } else {
            System.out.println("mode invalide");
        }
    }
}