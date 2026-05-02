package board;

import cell.Cell;

/**
 * Represents a 2D board made of cells.
 */
public abstract class Board {
    protected Cell[][] board;
    protected int largeur;
    protected int hauteur;

    /**
     * Creates a board with the given size.
     * @param largeur board width
     * @param hauteur board height
     */
    public Board(int largeur, int hauteur) {
        if (largeur <= 0 || hauteur <= 0)
            throw new IllegalArgumentException("Invalid board size");
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    protected abstract void initBoard();

    /**
     * Checks if a position is inside the board.
     * @param x column index
     * @param y row index
     * @return true if inside the board
     */
    public boolean inBoard(int x, int y) {
        return x >= 0 && x < largeur && y >= 0 && y < hauteur;
    }

    /**
     * Returns the cell at the given position.
     * @param x column index
     * @param y row index
     * @return the cell at (x, y)
     */
    public Cell getCell(int x, int y) {
        if (!inBoard(x, y))
            throw new IndexOutOfBoundsException();
        return board[y][x];
    }

    /**
     * @return the board width
     */
    public int getLargeur() {
        return largeur;
    }

    /**
     * @return the board height
     */
    public int getHauteur() {
        return hauteur;
    }

    /**
     * Replaces a cell at the given position.
     * @param x column index
     * @param y row index
     * @param c new cell
     */
    public void putCell(int x, int y, Cell c) {
        if (!inBoard(x, y))
            throw new IndexOutOfBoundsException();
        if (c == null)
            throw new IllegalArgumentException("Cell is null");
        board[y][x] = c;
    }

    /**
     * Returns a neighboring cell using a direction.
     * @param pos starting cell
     * @param dx horizontal move
     * @param dy vertical move
     * @return the neighbor cell or null if outside
     */
    public Cell move(Cell pos, int dx, int dy) {
        int nx = pos.getIndex1() + dx;
        int ny = pos.getIndex2() + dy;
        if (!inBoard(nx, ny))
            return null;
        return getCell(nx, ny);
    }

    /**
     * Text representation of the board.
     * @return a string showing the grid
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
