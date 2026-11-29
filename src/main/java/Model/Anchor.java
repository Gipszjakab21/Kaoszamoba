package Model;

public class Anchor extends Piece {

    public Anchor(Player owner){
        super(owner);
    }

    @Override
    public boolean fallsToEdge(){
        return true;
    }

    @Override
    public PieceType getType(){
        return PieceType.ANCHOR;
    }
}
