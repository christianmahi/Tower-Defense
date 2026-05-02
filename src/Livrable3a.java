import ballon.Ballon;
import ballon.EasyBallon;
import ballon.HaramBallon;
import ballon.MidBallon;
import board.ClassicalBoard;
import board.Way;
import board.WayGenerator;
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

/** Main class for livrable 3a. */
public class Livrable3a {

    /** Create a random balloon. */
    private static Ballon randomBallon(Way way, Random r) {
        int type = r.nextInt(3);
        if (type == 0)
            return new EasyBallon(way);
        if (type == 1)
            return new MidBallon(way);
        return new HaramBallon(way);
    }

    /** Pick a cell near a path cell at a given index ratio. */
    private static Cell cellNearPathAt(ClassicalBoard board, Way way, double ratio, Random r) {
        List<Cell> path = way.getCases();
        int index = Math.min(path.size() - 1, Math.max(0, (int) (path.size() * ratio)));
        Cell c = path.get(index);

        int[][] dirs = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

        for (int tries = 0; tries < 20; tries++) {
            int[] d = dirs[r.nextInt(dirs.length)];
            int nx = c.getIndex1() + d[0];
            int ny = c.getIndex2() + d[1];

            if (board.inBoard(nx, ny)) {
                Cell candidate = board.getCell(nx, ny);
                if (!way.contains(candidate))
                    return candidate;
            }
        }

        return c;
    }

    /** Run simulation. */
    public static void main(String[] args) {
        int largeur = Integer.parseInt(args[0]);
        int hauteur = Integer.parseInt(args[1]);
        int nbBallons = Integer.parseInt(args[2]);

        ClassicalBoard board = new ClassicalBoard(largeur, hauteur);
        Way way = WayGenerator.randomWay(board);

        Random r = new Random();

        List<Ballon> ballons = new ArrayList<>();
        for (int i = 0; i < nbBallons; i++) {
            Ballon b = randomBallon(way, r);
            b.setSpeed(1000 + r.nextInt(2001));
            ballons.add(b);
        }

        List<Tour> tours = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            tours.add(new FreezesTower(cellNearPathAt(board, way, 0.10, r)));
            tours.add(new SlowTower(cellNearPathAt(board, way, 0.20, r)));
            tours.add(new MonkeyTower(cellNearPathAt(board, way, 0.35, r)));
            tours.add(new TurretTower(cellNearPathAt(board, way, 0.45, r)));
            tours.add(new MonkeyElite(cellNearPathAt(board, way, 0.60, r)));
            tours.add(new Gorilla(cellNearPathAt(board, way, 0.75, r)));
            tours.add(new BombTower(cellNearPathAt(board, way, 0.85, r)));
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

                if (b.isFinished()) {
                    System.out.println(t + " balloon exits");
                    it.remove();
                    continue;
                }

                if (b.isDead()) {
                    System.out.println(t + " balloon destroyed");
                    it.remove();
                }
            }

            t += dt;
        }
    }
}