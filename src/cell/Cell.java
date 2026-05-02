package cell;

import java.util.Objects;

/**
 * Represents a single coordinate on the game board.
 */
public class Cell {

    /** The X-coordinate (horizontal index) of the cell. */
    protected int index1;
    /** The Y-coordinate (vertical index) of the cell. */
    protected int index2;

    /**
     * Constructs a cell with specific coordinates.
     * @param index1 the x coordinate
     * @param index2 the y coordinate
     */
    public Cell(int index1, int index2) {
        this.index1 = index1;
        this.index2 = index2;
    }

    /**
     * Gets the X coordinate.
     * @return the x coordinate of the cell
     */
    public int getIndex1() { return index1; }

    /**
     * Gets the Y coordinate.
     * @return the y coordinate of the cell
     */
    public int getIndex2() { return index2; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cell cell = (Cell) o;
        return index1 == cell.index1 && index2 == cell.index2;
    }

    @Override
    public int hashCode() { return Objects.hash(index1, index2); }

    @Override
    public String toString() { return "|🌳🌳|"; }
}