package board;

import cell.Cell;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a path (way) consisting of a sequence of cells.
 */
public class Way {

    private List<Cell> cells;

    /**
     * Constructs an empty path.
     */
    public Way() {
        this.cells = new ArrayList<>();
    }

    /**
     * Constructs a path from a specific list of cells.
     * @param cells the list of cells forming the path
     * @throws IllegalArgumentException if the list is null or empty
     */
    public Way(List<Cell> cells) {
        if (cells == null || cells.isEmpty())
            throw new IllegalArgumentException("Cell list cannot be null or empty");
        this.cells = cells;
    }

    /**
     * Returns the starting cell of the path.
     * @return the first cell, or null if the path is empty
     */
    public Cell getDepart() {
        return cells.isEmpty() ? null : cells.get(0);
    }

    /**
     * Returns the final cell (destination) of the path.
     * @return the last cell, or null if the path is empty
     */
    public Cell getArrived() {
        return cells.isEmpty() ? null : cells.get(cells.size() - 1);
    }

    /**
     * Adds a new cell to the end of the path.
     * @param c the cell to add
     */
    public void addCell(Cell c) {
        cells.add(c);
    }

    /**
     * Returns the list of all cells in the path.
     * @return the list of cells
     */
    public List<Cell> getCases() {
        return cells;
    }

    /**
     * Returns the length of the path (total number of cells).
     * @return the path length
     */
    public int longueur() {
        return cells.size();
    }

    /**
     * Returns the next cell in the sequence following the given cell.
     * @param current the reference cell
     * @return the next cell in the path, or null if not found or if it's the last cell
     */
    public Cell getNext(Cell current) {
        int index = cells.indexOf(current);
        if (index == -1 || index == cells.size() - 1)
            return null;
        return cells.get(index + 1);
    }

    /**
     * Checks if a specific cell is part of this path.
     * @param c the cell to check
     * @return true if the cell is in the path, false otherwise
     */
    public boolean contains(Cell c) {
        return cells.contains(c);
    }
}