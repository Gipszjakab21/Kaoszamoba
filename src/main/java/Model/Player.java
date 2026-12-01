package Model;

import java.util.ArrayList;
import java.util.List;

//An active player
public class Player {
    private final String name;
    private final Army army; //The army of the player
    private final List<Coordinate> blindspots; //The list of coordinates the player placed unrevealed blinspots on

    public Player(String name, Army army){
        this.name=name;
        this.army=army;
        blindspots=new ArrayList<>();
    }
    
    /**
     * Uses up (takes away) a piece out of the player's army
     * @param type The type of piece to use up (take away)
     * @return true if the player had a piece of that type, false if they are out of it
     */
    public boolean usePiece(PieceType type){
        return army.usePiece(type);
    }

    //Adds the coordinate to the list of blindspots
    public void addBlindspot(int row, int column){
        blindspots.add(new Coordinate(row, column));
    }

    /**
     * Clears the blindspot list while returning its content.
     * @return The copy of the list.
     */
    public List<Coordinate> emptyBlindspots(){
        List<Coordinate> copy=new ArrayList<>(blindspots);
        blindspots.clear();
        return copy;
    }

    public String getName(){
        return name;
    }

    /**
     * For testing purposes
     * @return A copy of the list of blindspots
     */
    public List<Coordinate> getBlindspotList(){
        return new ArrayList<>(blindspots);
    }
}
