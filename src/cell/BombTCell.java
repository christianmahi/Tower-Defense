package cell;

public class BombTCell extends Cell {
    public BombTCell(int index1, int index2){
        super(index1, index2);
    }

    @Override
    public String toString() { return "|💣💣|"; }
}
