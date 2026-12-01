import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;

import java.util.List;

import org.junit.Test;

import Model.Anchor;
import Model.Board;
import Model.Chameleon;
import Model.Concrete;
import Model.Piece;
import Model.PieceType;
import Model.Player;
import Model.Simple;

public class boardTest {

    @Test
    public void place(){
        Board b=new Board();
        b.place(1, 2, new Simple(null));
        b.place(10, 0, new Chameleon(null));
        b.place(5, 5, new Concrete(null));

        //They are actually on the board
        assertEquals(PieceType.SIMPLE, b.getBoard()[1][2].getType());
        assertEquals(PieceType.CHAMELEON, b.getBoard()[10][0].getType());
        assertEquals(PieceType.CONCRETE, b.getBoard()[5][5].getType());
    }

    @Test
    public void setColumn(){
        Board b=new Board();
        Piece[] newColumn=new Piece[b.getSIZE()];

        //I fill up the new column with Anchors
        for (int i=0; i<b.getSIZE(); i++){
            newColumn[i]=new Anchor(null);
        }

        //I set it as the new column
        Board.setColumn(b.getBoard(), newColumn, 2);

        for (int i=0; i<b.getSIZE(); i++){
            assertEquals(PieceType.ANCHOR, b.getBoard()[i][2].getType());
        }
    }

    @Test
    public void setRow(){
        Board b=new Board();
        Piece[] newRow=new Piece[b.getSIZE()];

        //I fill up the new row with Chameleons
        for (int i=0; i<b.getSIZE(); i++){
            newRow[i]=new Chameleon(null);
        }

        //I set it as the new row
        Board.setRow(b.getBoard(), newRow, 11);

        for (int i=0; i<b.getSIZE(); i++){
            assertEquals(PieceType.CHAMELEON, b.getBoard()[11][i].getType());
        }
    }

    @Test
    public void segment(){
        Piece[] array=new Piece[15];

        array[0]=new Simple(null);
        array[1]=new Anchor(null);
        array[2]=new Simple(null);
        array[3]=new Concrete(null);
        array[4]=new Concrete(null);
        array[5]=null;
        array[6]=new Simple(null);
        array[7]=null;
        array[8]=new Chameleon(null);
        array[9]=new Concrete(null);
        array[10]=null;
        array[11]=new Simple(null);
        array[12]=new Simple(null);
        array[13]=new Concrete(null);
        array[14]=new Chameleon(null);

        List segmented=Board.segment(array);
        
        //It is divided int eight segments
        assertEquals(8, segmented.size());
    }

    @Test
    public void chameleonSwitch(){
        Board fullOfChameleons=new Board();
        Player p1=new Player("A", null);
        Player p2=new Player("B", null);

        for (int i=0; i<Board.getSIZE(); i++){
            for (int j=0; j<Board.getSIZE(); j++){
                fullOfChameleons.getBoard()[i][j]=new Chameleon(p1);
            }
        }

        //now I switch the owners
        fullOfChameleons.chameleonSwitch(p1, p2);

        //Did they really switch? All of them?
        for (int i=0; i<Board.getSIZE(); i++){
            for (int j=0; j<Board.getSIZE(); j++){
                assertEquals(p2, fullOfChameleons.getBoard()[i][j].getOwner());
            }
        }
    }

    @Test
    public void checkWinVertical(){
        Board b=new Board();
        Player p1=new Player("A", null);
        Player p2=new Player("B", null);

        //Empty board, nobody wins
        assertNull(b.checkWin(p1, p2));

        //Now I place four in a row - not enough
        b.place(4, 5, new Simple(p1));
        b.place(5, 5, new Chameleon(p1));
        b.place(6, 5, new Simple(p1));
        b.place(7, 5, new Anchor(p1));

        //Still nobody wins
        assertNull(b.checkWin(p1, p2));

        //I place the fifth
        b.place(8, 5, new Concrete(p1));

        //Now p1 wins
        assertEquals(p1, b.checkWin(p1, p2));
    }

    @Test
    public void checkWinHorizontal(){
        Board b=new Board();
        Player p1=new Player("A", null);
        Player p2=new Player("B", null);

        //Four in a row - not enough
        b.place(4, 5, new Simple(p2));
        b.place(4, 6, new Chameleon(p2));
        b.place(4, 7, new Simple(p2));
        b.place(4, 8, new Anchor(p2));

        //Nobody wins
        assertNull(b.checkWin(p1, p2));

        //I place the fifth
        b.place(4, 9, new Concrete(p2));

        //Now p2 wins
        assertEquals(p2, b.checkWin(p1, p2));
    }

    @Test
    public void checkWinDiagonal(){
        Board b=new Board();
        Player p1=new Player("A", null);
        Player p2=new Player("B", null);

        //Four in a row - not enough
        b.place(4, 5, new Simple(p2));
        b.place(5, 6, new Chameleon(p2));
        b.place(6, 7, new Simple(p2));
        b.place(7, 8, new Anchor(p2));

        //Nobody wins
        assertNull(b.checkWin(p1, p2));

        //I place the fifth
        b.place(8, 9, new Concrete(p2));

        //Now p1 wins
        assertEquals(p2, b.checkWin(p1, p2));
    }
}
