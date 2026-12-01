import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.io.File;
import java.io.IOException;

import org.junit.Test;

import Model.Army;
import Model.PieceType;

public class armyTest {
    
    @Test
    public void constructor1(){
        Army a=new Army(1,2,3,4);
        
        assertEquals(Integer.valueOf(1), a.getPieceMap().get(PieceType.ANCHOR));
        assertEquals(Integer.valueOf(2), a.getPieceMap().get(PieceType.CONCRETE));
        assertEquals(Integer.valueOf(3), a.getPieceMap().get(PieceType.CHAMELEON));
        assertEquals(Integer.valueOf(4), a.getPieceMap().get(PieceType.BLINDSPOT));
    }

    @Test
    public void constructor2(){
        Army toCopy=new Army(2, 4, 6, 8);
        Army a=new Army(toCopy);

        assertEquals(Integer.valueOf(2), a.getPieceMap().get(PieceType.ANCHOR));
        assertEquals(Integer.valueOf(4), a.getPieceMap().get(PieceType.CONCRETE));
        assertEquals(Integer.valueOf(6), a.getPieceMap().get(PieceType.CHAMELEON));
        assertEquals(Integer.valueOf(8), a.getPieceMap().get(PieceType.BLINDSPOT));
    }

    @Test
    public void usePiece(){
        Army noBlindspot=new Army(1,4,1,0);

        assertEquals(false, noBlindspot.usePiece(PieceType.BLINDSPOT));
        assertEquals(true, noBlindspot.usePiece(PieceType.ANCHOR)); //I take out the only Anchor
        assertEquals(false, noBlindspot.usePiece(PieceType.ANCHOR)); //No more Anchors
        assertEquals(false, noBlindspot.usePiece(PieceType.ANCHOR)); //Still

        //It really takes them out
        assertEquals(Integer.valueOf(0), noBlindspot.getPieceMap().get(PieceType.BLINDSPOT));
        assertEquals(Integer.valueOf(0), noBlindspot.getPieceMap().get(PieceType.ANCHOR));
        //But leaves the rest unchanged
        assertEquals(Integer.valueOf(4), noBlindspot.getPieceMap().get(PieceType.CONCRETE));
        assertEquals(Integer.valueOf(1), noBlindspot.getPieceMap().get(PieceType.CHAMELEON));
    }

    @Test
    public void loadSuccess(){
        Army def=new Army(0, 0, 0, 0);
        try {
            def.load(new File("configs/defArmyConfig.txt")); //This file needs to exist
        } catch (IOException e) {

        }

        //It loaded them correctly
        assertEquals(Integer.valueOf(3), def.getPieceMap().get(PieceType.ANCHOR));
        assertEquals(Integer.valueOf(5), def.getPieceMap().get(PieceType.CONCRETE));
        assertEquals(Integer.valueOf(4), def.getPieceMap().get(PieceType.CHAMELEON));
        assertEquals(Integer.valueOf(7), def.getPieceMap().get(PieceType.BLINDSPOT));
    }

    @Test
    public void loadFail() {
        Army toBeLoaded=new Army(1,1,1,1);
        assertThrows(IOException.class, ()->toBeLoaded.load(new File("doesnotexist.txt")));
    }

    
}
