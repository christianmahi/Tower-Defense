package cell;

/**
 * Special cell representing a path
 * It is displayed with '#'
 */
public class Cellway extends Cell {

    /**
     * Creates a path cell at the given coordinates
     * @param index1 column 
     * @param index2 row 
     */
    public Cellway(int index1, int index2) {
        super(index1, index2);
    }

    /**
     * Character used to display this path cell
     * @return "#" 
     */
    @Override
    public String toString() {
        return "|🚟🚟|";
    }
}
