package Model;

//A class to efficiently store the positions of Blindspots
public class Coordinate {
    private final int row;
    private final int column;
    public Coordinate(int row, int column){
        this.row=row;
        this.column=column;
    }

    public int getRow(){
        return row;
    }

    public int getColumn(){
        return column;
    }
}
