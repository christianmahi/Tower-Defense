package cell;

public class FreezeCell extends Cell{
    public FreezeCell(int index1, int index2){
        super(index1, index2);
    }
    @Override
    public String toString() { return "|🌬️❄️❄️❄️|"; }
}
