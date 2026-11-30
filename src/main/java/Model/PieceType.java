package Model;

//An enum containing the types of pieces
public enum PieceType {
    SIMPLE("EGYSZERŰ"),
    ANCHOR("VASMACSKA"),
    CONCRETE("BETONTÖMB"),
    CHAMELEON("KAMÉLEON"),
    BLINDSPOT("VAKFOLT");

    private final String hungarianName; //The hungarian name of the enum to display

    private PieceType(String hName){
        this.hungarianName=hName;
    }

    @Override
    public String toString(){
        return hungarianName;
    }
}
