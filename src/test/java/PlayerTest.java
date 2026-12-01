import static org.junit.Assert.assertEquals;

import org.junit.Test;

import Model.Army;
import Model.Player;

public class PlayerTest {
    Player p=new Player("János bácsi", new Army(1, 2, 3, 4));

    @Test
    public void constructor(){
        assertEquals("János bácsi", p.getName());
    }

    @Test
    public void addBlindspot(){
        p.addBlindspot(12, 12);
        p.addBlindspot(0, 0);
        p.addBlindspot(2, 8);

        assertEquals(12, p.getBlindspotList().get(0).getRow());
        assertEquals(12, p.getBlindspotList().get(0).getColumn());
        assertEquals(0, p.getBlindspotList().get(1).getRow());
        assertEquals(0, p.getBlindspotList().get(1).getColumn());
        assertEquals(2, p.getBlindspotList().get(2).getRow());
        assertEquals(8, p.getBlindspotList().get(2).getColumn());
    }

    @Test
    public void emptyBlindspots(){
        p.addBlindspot(0, 0);
        p.addBlindspot(1, 10);

        //It gives back the list
        assertEquals(10, p.emptyBlindspots().get(1).getColumn());

        //And it also clears it
        assertEquals(0, p.getBlindspotList().size());
    }
}
