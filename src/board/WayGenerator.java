package board;

import cell.Cell;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Utility class used to generate paths across the board.
 */
public class WayGenerator {

    /**
     * Generates a random path on the board.
     * * @param b the board on which to generate the path
     * @return a randomly generated Way
     */
    public static Way randomWay(Board b) {
        Random r = new Random();
        List<Cell> pathCells = new ArrayList<>();

        // Start at a random row on the first column
        int x = 0;
        int y = r.nextInt(b.getHauteur());

        pathCells.add(b.getCell(x, y));

        // Iterate until the path reaches the last column
        while (x < b.getLargeur() - 1) {
            int choice = r.nextInt(3);
            int nx = x;
            int ny = y;

            if (choice == 0)      // Move Right
                nx++;
            else if (choice == 1) // Move Up
                ny--;
            else if (choice == 2) // Move Down
                ny++;

            // Ensure the move stays within board boundaries and avoids self-intersection
            if (b.inBoard(nx, ny) && !contains(pathCells, nx, ny)) {
                pathCells.add(b.getCell(nx, ny));
                x = nx;
                y = ny;
            }
        }

        return new Way(pathCells);
    }

    /**
     * Checks if a cell with the given coordinates is already present in the list.
     * * @param list the list of cells to check
     * @param x    the x-coordinate (column)
     * @param y    the y-coordinate (row)
     * @return true if a cell with these coordinates exists in the list, false otherwise
     */
    private static boolean contains(List<Cell> list, int x, int y) {
        for (Cell c : list) {
            if (c.getIndex1() == x && c.getIndex2() == y)
                return true;
        }
        return false;
    }
}