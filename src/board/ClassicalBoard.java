package board;

import cell.BombTCell;
import cell.Cell;
import cell.Cellway;
import cell.DENACell;
import cell.FreezeCell;
import cell.GorillaCell;
import cell.MonkeyECell;
import cell.MonkeyTCell;
import cell.SlowCell;
import cell.TourCell;
import cell.TurretCell;
import tower.BombTower;
import tower.DENA;
import tower.FreezesTower;
import tower.Gorilla;
import tower.MonkeyElite;
import tower.MonkeyTower;
import tower.SlowTower;
import tower.Tour;
import tower.TurretTower;

/**
 * A board with a single random path.
 */
public class ClassicalBoard extends Board {

    private Way way;

    /**
     * Creates a new ClassicalBoard with the given width and height.
     * 
     * @param l The width of the board
     * @param h The height of the board
     */
    public ClassicalBoard(int l, int h) {
        super(l, h);
        initBoard();
    }

    /**
     * Initializes the board and generates a random path.
     */
    @Override
    protected void initBoard() {
        board = new Cell[hauteur][largeur];

        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                board[y][x] = new Cell(x, y);
            }
        }

        way = WayGenerator.randomWay(this);

      for (Cell c : way.getCases()) {
            putCell(c.getIndex1(), c.getIndex2(),
                    new Cellway(c.getIndex1(), c.getIndex2()));
        }

    }

    /**
     * Gets the path of the board.
     * 
     * @return the Way object representing the path
     */
    public Way getWay() {
        return way;
    }

    /**
     * Checks if a tower can be placed on the given cell.
     * 
     * @param cell the cell to check
     * @return true if the cell is not occuped
     */
    public boolean canPlaceTower(Cell cell) {
        return !(cell instanceof Cellway) && !(cell instanceof BombTCell) && !(cell instanceof DENACell) && !(cell instanceof FreezeCell) && !(cell instanceof GorillaCell) && !(cell instanceof MonkeyECell) && !(cell instanceof MonkeyTCell) && !(cell instanceof SlowCell) && !(cell instanceof TourCell) && !(cell instanceof TurretCell); 
    }

    /**
     * Returns the cell at the given coordinates.
     * 
     * @param x horizontal coordinate
     * @param y vertical coordinate
     * @return the Cell at (x,y)
     */
    @Override
    public Cell getCell(int x, int y) {
        if (!inBoard(x, y))
            return null;
        return board[y][x];
    }

    /**
     * Moves a cell by (dx, dy) and returns the cell at the new position.
     * 
     * @param c  starting cell
     * @param dx delta x
     * @param dy delta y
     * @return the cell at the new coordinates, or null if out of board
     */

    public Cell move(Cell c, int dx, int dy) {
        int newX = c.getIndex1() + dx;
        int newY = c.getIndex2() + dy;
        if (!inBoard(newX, newY))
            return null;
        return getCell(newX, newY);
    }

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
    public void removeTowerCell(Cell c) {
        int x = c.getIndex1();
        int y = c.getIndex2();
    
        putCell(x, y, new Cell(x, y));
    }
}