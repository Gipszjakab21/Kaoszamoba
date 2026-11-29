package Model;

public class Simple extends Piece {
    public Simple(Player owner){
        super(owner);
    }

    @Override
    public PieceType getType(){
        return PieceType.SIMPLE;
    }
}
