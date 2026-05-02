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
import tower.BombTower;
import tower.FreezesTower;
import tower.Gorilla;
import tower.MonkeyElite;
import tower.MonkeyTower;
import tower.SlowTower;
import tower.Tour;
import tower.TurretTower;
import cell.*;

/** Main class for livrable 4b. */
public class Livrable4b {

    /** Create a random balloon. */
    private static Ballon randomBallon(Way way, Random r) {
        int type = r.nextInt(3);
        if (type == 0)
            return new EasyBallon(way);
        if (type == 1)
            return new MidBallon(way);
        return new HaramBallon(way);
    }

    /** Build straight ways. */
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
                if (usedRows.contains(y))
                    continue;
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
                if (usedCols.contains(x))
                    continue;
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

    /** Pick a cell near a way at a given ratio. */
    private static Cell cellNearWayAt(Board board, Way way, double ratio, Random r) {
        List<Cell> path = way.getCases();
        int index = Math.min(path.size() - 1, Math.max(0, (int) (path.size() * ratio)));
        Cell c = path.get(index);

        int[][] dirs = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

        for (int tries = 0; tries < 20; tries++) {
            int[] d = dirs[r.nextInt(dirs.length)];
            int nx = c.getIndex1() + d[0];
            int ny = c.getIndex2() + d[1];

            if (board.inBoard(nx, ny)) {
                return board.getCell(nx, ny);
            }
        }

        return c;
    }

    /** Apply one evolution if possible. */
    private static String applyEvolution(Tour t, Random r) {
        if (t instanceof MonkeyTower) {
            int e = r.nextInt(3) + 1;
            ((MonkeyTower) t).applyEvolution(e);
            return "MonkeyTower evolution " + e + " applied";
        }
        if (t instanceof MonkeyElite) {
            int e = r.nextInt(2) + 1;
            ((MonkeyElite) t).applyEvolution(e);
            return "MonkeyElite evolution " + e + " applied";
        }
        if (t instanceof TurretTower) {
            int e = r.nextInt(2) + 1;
            ((TurretTower) t).applyEvolution(e);
            return "TurretTower evolution " + e + " applied";
        }
        if (t instanceof Gorilla) {
            int e = r.nextInt(3) + 1;
            ((Gorilla) t).applyEvolution(e);
            return "Gorilla evolution " + e + " applied";
        }
        if (t instanceof BombTower) {
            int e = r.nextInt(4) + 1;
            ((BombTower) t).applyEvolution(e);
            return "BombTower evolution " + e + " applied";
        }
        return t.getClass().getSimpleName() + " no evolution";
    }

    /** Remove one evolution if possible. */
    private static String removeEvolution(Tour t, Random r) {
        if (t instanceof MonkeyTower) {
            int e = r.nextInt(3) + 1;
            ((MonkeyTower) t).removeEvolution(e);
            return "MonkeyTower evolution " + e + " removed";
        }
        if (t instanceof MonkeyElite) {
            int e = r.nextInt(2) + 1;
            ((MonkeyElite) t).removeEvolution(e);
            return "MonkeyElite evolution " + e + " removed";
        }
        if (t instanceof TurretTower) {
            int e = r.nextInt(2) + 1;
            ((TurretTower) t).removeEvolution(e);
            return "TurretTower evolution " + e + " removed";
        }
        if (t instanceof Gorilla) {
            int e = r.nextInt(3) + 1;
            ((Gorilla) t).removeEvolution(e);
            return "Gorilla evolution " + e + " removed";
        }
        if (t instanceof BombTower) {
            int e = r.nextInt(4) + 1;
            ((BombTower) t).removeEvolution(e);
            return "BombTower evolution " + e + " removed";
        }
        return t.getClass().getSimpleName() + " no evolution";
    }

    private static void refreshGridWithTowers(VarianteBoard board, List<Tour> tours) {
        for (Tour t : tours) {
            Cell pos = t.getPosition();
            Cell rep;

            if (t instanceof MonkeyTower)
                rep = new MonkeyTCell(pos.getIndex1(), pos.getIndex2());
            else if (t instanceof BombTower)
                rep = new BombTCell(pos.getIndex1(), pos.getIndex2());
            else if (t instanceof TurretTower)
                rep = new TurretCell(pos.getIndex1(), pos.getIndex2());
            else if (t instanceof SlowTower)
                rep = new SlowCell(pos.getIndex1(), pos.getIndex2());
            else if (t instanceof FreezesTower)
                rep = new FreezeCell(pos.getIndex1(), pos.getIndex2());
            else
                rep = new TourCell(pos.getIndex1(), pos.getIndex2());

            board.putCell(pos.getIndex1(), pos.getIndex2(), rep);
        }
    }

    /** Run simulation. */
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("usage: java -cp classes Livrable4b <width> <height> <nbChemins>");
            return;
        }

        int largeur = Integer.parseInt(args[0]);
        int hauteur = Integer.parseInt(args[1]);
        int nbChemins = Integer.parseInt(args[2]);

        Random r = new Random();

        VarianteBoard board = new VarianteBoard(largeur, hauteur);
        List<Way> ways = buildStraightWays(board, nbChemins, r);

        List<Tour> tours = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            Way way = ways.get(r.nextInt(ways.size()));

            tours.add(new FreezesTower(cellNearWayAt(board, way, 0.10, r)));
            tours.add(new SlowTower(cellNearWayAt(board, way, 0.20, r)));
            tours.add(new MonkeyTower(cellNearWayAt(board, way, 0.35, r)));
            tours.add(new TurretTower(cellNearWayAt(board, way, 0.45, r)));
            tours.add(new MonkeyElite(cellNearWayAt(board, way, 0.60, r)));
            tours.add(new Gorilla(cellNearWayAt(board, way, 0.75, r)));
            tours.add(new BombTower(cellNearWayAt(board, way, 0.85, r)));
        }

        refreshGridWithTowers(board, tours);

        for (int manche = 1; manche <= 10; manche++) {
            System.out.println();
            System.out.println("========== MANCHE " + manche + " ==========");
            System.out.println(board);

            if (manche <= 5) {
                for (Tour t : tours) {
                    System.out.println(applyEvolution(t, r));
                }
            } else {
                for (Tour t : tours) {
                    System.out.println(removeEvolution(t, r));
                }
            }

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

            while (!ballons.isEmpty()) {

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

                for (Tour tour : tours) {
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
                        it.remove();
                        previousFrozen.remove(b);
                        continue;
                    }

                    if (b.isFinished()) {
                        System.out.println(t + " balloon exits");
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

        System.out.println();
        System.out.println("Simulation terminee.");
    }
}