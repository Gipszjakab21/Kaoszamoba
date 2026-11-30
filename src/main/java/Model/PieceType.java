package Model;

public enum PieceType {
    SIMPLE("EGYSZERŰ"),
    ANCHOR("VASMACSKA"),
    CONCRETE("BETONTÖMB"),
    CHAMELEON("KAMÉLEON"),
    BLINDSPOT("VAKFOLT");

    private final String hungarianName;

    private PieceType(String hName){
        this.hungarianName=hName;
    }

    @Override
    public String toString(){
        return hungarianName;
    }
}
