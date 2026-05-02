import ballon.*;
import board.ClassicalBoard;
import board.Way;
import java.util.Random;

public class Livrable2a {

    private static void usage() {
        System.out.println("usage: java -cp classes Livrable2a <width> <height> <nb_ballons>");
        System.out.println("ex:    java -cp classes Livrable2a 11 11 10");
    }

    private static Ballon randomBallon(Way way, Random r) {
        int t = r.nextInt(3);
        if (t == 0) return new EasyBallon(way);
        if (t == 1) return new MidBallon(way);
        return new HaramBallon(way);
    }

    public static void main(String[] args) {
        if (args.length != 3) {
            usage();
            return;
        }

        int w = Integer.parseInt(args[0]);
        int h = Integer.parseInt(args[1]);
        int n = Integer.parseInt(args[2]);

        if (w <= 0 || h <= 0 || n <= 0) {
            usage();
            return;
        }

        ClassicalBoard board = new ClassicalBoard(w, h);
        Way way = board.getWay();

        Ballon[] ballons = new Ballon[n];
        Random r = new Random();
        for (int i = 0; i < n; i++) {
            ballons[i] = randomBallon(way, r);
        }

        long currentTime = 0;
        boolean allDone = false;

        while (!allDone) {
            allDone = true;
            for (Ballon b : ballons) {
                if (!b.isFinished()) {
                    if (b.canMove(currentTime)) {
                        b.move(currentTime);
                    }
                    allDone = false;
                }
            }
            currentTime++;
        }

        System.out.println(board);

        for (int i = 0; i < n; i++) {
            System.out.println(
                "Balloon " + i
                + " type = " + ballons[i].getClass().getSimpleName()
                + " exitTime = " + ballons[i].getExitTime()
            );
        }
    }
}