import ballon.*;
import board.*;
import java.util.List;
import java.util.Random;

public class Livrable2b {

    private static void usage() {
        System.out.println("usage: java -cp classes Livrable2b <width> <height> <level>");
        System.out.println("ex:    java -cp classes Livrable2b 11 11 4");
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
        int level = Integer.parseInt(args[2]);

        if (w <= 0 || h <= 0 || level <= 0) {
            usage();
            return;
        }

        VarianteBoard board = new VarianteBoard(w, h);
        while (board.getLevel() < level) board.changeLevel();

        List<Way> ways = board.getWays();
        Ballon[] ballons = new Ballon[ways.size()];
        Random r = new Random();

        for (int i = 0; i < ways.size(); i++) {
            ballons[i] = randomBallon(ways.get(i), r);
        }

        long t = 0;
        boolean allDone = false;
        while (!allDone) {
            allDone = true;
            for (Ballon b : ballons) {
                if (!b.isFinished()) {
                    b.move(t);
                    allDone = false;
                }
            }
            t++;
        }

        System.out.println(board);
        for (int i = 0; i < ballons.length; i++) {
            System.out.println(
                "path " + i
                + " balloon " + ballons[i].getClass().getSimpleName()
                + " exitTime = " + ballons[i].getExitTime()
            );
        }
    }
}