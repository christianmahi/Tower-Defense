import ballon.Ballon;
import ballon.EasyBallon;
import ballon.HaramBallon;
import ballon.MidBallon;
import board.Board;
import board.VarianteBoard;
import board.Way;
import cell.Cell;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import tower.BombTower;
import tower.FreezesTower;
import tower.Gorilla;
import tower.MonkeyElite;
import tower.MonkeyTower;
import tower.SlowTower;
import tower.Tour;
import tower.TurretTower;

/** Main class for livrable 3b. */
public class Livrable3b {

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
                    for (int x = 0; x < b.getLargeur(); x++)
                        cells.add(b.getCell(x, y));
                } else {
                    for (int x = b.getLargeur() - 1; x >= 0; x--)
                        cells.add(b.getCell(x, y));
                }
            } else {
                int x = r.nextInt(b.getLargeur());
                if (usedCols.contains(x))
                    continue;
                usedCols.add(x);

                boolean topToBottom = r.nextBoolean();
                if (topToBottom) {
                    for (int y = 0; y < b.getHauteur(); y++)
                        cells.add(b.getCell(x, y));
                } else {
                    for (int y = b.getHauteur() - 1; y >= 0; y--)
                        cells.add(b.getCell(x, y));
                }
            }

            ways.add(new Way(cells));
        }

        return ways;
    }

    /** Pick a cell near a path cell at a given index ratio. */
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

    /** Run simulation. */
    public static void main(String[] args) {
        int largeur = Integer.parseInt(args[0]);
        int hauteur = Integer.parseInt(args[1]);
        int nbChemins = Integer.parseInt(args[2]);

        Random r = new Random();

        VarianteBoard board = new VarianteBoard(largeur, hauteur);
        List<Way> ways = buildStraightWays(board, nbChemins, r);

        List<Ballon> ballons = new ArrayList<>();
        for (Way w : ways) {
            Ballon b = randomBallon(w, r);
            b.setSpeed(1000 + r.nextInt(2001));
            ballons.add(b);
        }

        List<Tour> tours = new ArrayList<>();
        for (Way way : ways) {
            tours.add(new FreezesTower(cellNearWayAt(board, way, 0.10, r)));
            tours.add(new SlowTower(cellNearWayAt(board, way, 0.20, r)));
            tours.add(new MonkeyTower(cellNearWayAt(board, way, 0.35, r)));
            tours.add(new TurretTower(cellNearWayAt(board, way, 0.45, r)));
            tours.add(new MonkeyElite(cellNearWayAt(board, way, 0.60, r)));
            tours.add(new Gorilla(cellNearWayAt(board, way, 0.75, r)));
            tours.add(new BombTower(cellNearWayAt(board, way, 0.85, r)));
        }

        long t = 0;
        long dt = 100;
        
        while (!ballons.isEmpty()) {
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

            List<Ballon> copy = new ArrayList<>(ballons);

            for (Iterator<Ballon> it = ballons.iterator(); it.hasNext();) {
                Ballon b = it.next();
                int idx = copy.indexOf(b);

                if (b.canMove(t)) {
                    b.move(t);
                }

                if (idx >= 0 && frozenBefore.get(idx) && !b.isFrozen(t + dt)) {
                    System.out.println((t + dt) + " balloon restarted");
                }

                if (b.isDead()) {
                    System.out.println(t + " balloon destroyed");
                    it.remove();
                    continue;
                }

                if (b.isFinished()) {
                    System.out.println(t + " balloon exits");
                    it.remove();
                    continue;
                }
            }

            t += dt;
        }
    }
}