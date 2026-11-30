package Model;

//Abstract base class for the different pieces. More info 
public abstract class Piece {
    Player owner; //The player the piece belongs to

    Piece(Player owner){
        this.owner=owner;
    }

    /**
     * 
     * @return Whether the piece is affected by gravity (e.g. a Concrete is not but a Simple is)
     */
    public boolean isAffectedByGravity(){
        return true;
    }

    /**
     * 
     * @return Whether the piece falls all the way through certain pieces (e.g. the Anchor does, the Simple does not)
     */
    public boolean fallsToEdge(){
        return false;
    }

    public abstract PieceType getType();

    /**
     * Changes owner of the pieces that override it (e.g. the Chameleon)
     * @param newOwner
     */
    public void changeOwner(Player newOwner){
        //Void, it is a polymorph method, only the Chameleon changes owner
    }

    public Player getOwner(){
        return owner;
    }
}
