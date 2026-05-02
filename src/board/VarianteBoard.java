package board;

import cell.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import tower.*;

/**
 * A board with multiple full-length non-overlapping paths.
 * Each path is either a full row or a full column, allowing balloons to traverse the board.
 */
public class VarianteBoard extends Board {

    private int level = 1;
    private List<Way> ways;

    /**
     * Creates a VarianteBoard.
     * @param largeur board width
     * @param hauteur board height
     */
    public VarianteBoard(int largeur, int hauteur) {
        super(largeur, hauteur);
        ways = new ArrayList<>();
        initBoard();
    }

    /**
     * Initializes the board and generates paths.
     */
    @Override
    protected void initBoard() {
        board = new Cell[hauteur][largeur];

        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                board[y][x] = new Cell(x, y);
            }
        }

        generateWays();
    }

    /**
     * Generates non-overlapping full-length horizontal or vertical paths.
     */
 
    private void generateWays() {

    int maxWays = Math.max(1, Math.min(largeur, hauteur) / 2);

    if (ways.size() >= maxWays) {
        return;
    }

    Random r = new Random();
    boolean horizontal = r.nextBoolean();

    List<Cell> cells = new ArrayList<>();

    if (horizontal) {

        int y = r.nextInt(hauteur);

        boolean overlap = true;
        for (int x = 0; x < largeur; x++) {
            if (!(board[y][x] instanceof Cellway)) {
                overlap = false;
                break;
            }
        }

        if (overlap) return;

        for (int x = 0; x < largeur; x++) {
            Cellway c = new Cellway(x, y);
            putCell(x, y, c);
            cells.add(c);
        }

    } else {

        int x = r.nextInt(largeur);

        boolean overlap = true;
        for (int y = 0; y < hauteur; y++) {
            if (!(board[y][x] instanceof Cellway)) {
                overlap = false;
                break;
            }
        }

        if (overlap) return;

        for (int y = 0; y < hauteur; y++) {
            Cellway c = new Cellway(x, y);
            putCell(x, y, c);
            cells.add(c);
        }
    }

    ways.add(new Way(cells));
}
    /**
     * Returns all generated paths.
     * @return list of Way objects
     */
    public List<Way> getWays() {
        return ways;
    }

    /**
     * Returns current level.
     * @return level number
     */
    public int getLevel() {
        return level;
    }

    /**
     * Increases level and regenerates paths.
     */
    public void changeLevel() {
        level++;
        if (level % 3 == 0) {
            generateWays();
        }
    }

    /**
     * Places a tower visually on the board.
     * @param t tower to place
     */
    public void placeTowerCell(Tour t) {
        Cell c = t.getPosition();
        int x = c.getIndex1();
        int y = c.getIndex2();

        if (t instanceof MonkeyTower)
            putCell(x, y, new MonkeyTCell(x, y));
        else if (t instanceof MonkeyElite)
            putCell(x, y, new MonkeyECell(x, y));
        else if (t instanceof TurretTower)
            putCell(x, y, new TurretCell(x, y));
        else if (t instanceof BombTower)
            putCell(x, y, new BombTCell(x, y));
        else if (t instanceof FreezesTower)
            putCell(x, y, new FreezeCell(x, y));
        else if (t instanceof SlowTower)
            putCell(x, y, new SlowCell(x, y));
        else if (t instanceof Gorilla)
            putCell(x, y, new GorillaCell(x, y));
        else if (t instanceof DENA)
            putCell(x, y, new DENACell(x, y));
    }

    /**
     * Removes a tower and restores a normal cell.
     * @param c cell to reset
     */
    public void removeTowerCell(Cell c) {
        int x = c.getIndex1();
        int y = c.getIndex2();
        putCell(x, y, new Cell(x, y));
    }

    /**
     * Displays the board as text.
     * @return string representation of the board
     */
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                sb.append(board[y][x].toString());
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}