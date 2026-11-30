package Controller;

import static Model.PieceType.ANCHOR;
import static Model.PieceType.CHAMELEON;
import static Model.PieceType.CONCRETE;
import static Model.PieceType.SIMPLE;

import java.util.Random;
import java.util.Scanner;

import Model.Anchor;
import Model.Board;
import Model.Chameleon;
import Model.Concrete;
import Model.Coordinate;
import Model.Direction;
import Model.Piece;
import Model.PieceType;
import Model.Player;
import Model.Simple;


//Some attributes and methods are package-visibility for the Controller class
public class Game {
    boolean running;
    final Board board;
    final Player player1;
    final Player player2;
    Player current;  //The player to make the next move
    PieceType player1Type=null;
    PieceType player2Type=null;
    Direction nextGravDir;  //The direction of the next gravity wave
    int nextGravSteps;  //The remaining steps until the next gravity wave
    int chameleonSwitchSteps; //The remaining steps until the chameleons switch colors
    private static final Random random;
    static{
        random=new Random();
    }

    Game(Player player1, Player player2){
        running=true;
        this.player1=player1;
        this.player2=player2;
        board=new Board();
        this.current=player1;
        newGravityParameters();
        newChameleonSwitchSteps();
    }

    public boolean play(){
        newGravityParameters();
        int chameleonSwitchSteps=random.nextInt(10, 16); //The remaining steps until the chameleons switch owners
        Scanner s=new Scanner(System.in);
        Player winner=null;
        int i=0;
        do {
                System.out.print("Row: ");
                int row=s.nextInt()-1;
                System.out.print("Column: ");
                int column=s.nextInt()-1;
                s.nextLine();
                System.out.print("piece: ");
                String letter=s.nextLine();
                PieceType type;
                Piece newPiece;
                if (letter.equals("s")){
                    type=SIMPLE;
                    newPiece=new Simple(current);
                }
                else if (letter.equals("c")){
                    type=CONCRETE;
                    newPiece=new Concrete(current);
                }
                else if (letter.equals("x")){
                    type=CHAMELEON;
                    newPiece=new Chameleon(current);
                }
                else{
                    type=ANCHOR;
                    newPiece=new Anchor(current);
                }
                if(!letter.equals("b") && !letter.equals("sb") && (letter.equals("s") || current.usePiece(type)))
                    board.place(row, column, newPiece);
                else if (!letter.equals("b") && !letter.equals("sb")){
                    System.out.println("No more pieces.");
                    continue;
                }
                if (letter.equals("b")){
                    current.addBlindspot(row, column);
                }
                else if (letter.equals("sb")){
                    for (Coordinate c : current.emptyBlindspots()){
                        board.place(c.getRow(), c.getColumn(), new Simple(current));
                    }
                }
            chameleonSwitchSteps--;
            if (chameleonSwitchSteps==0){
                board.chameleonSwitch(player1, player2);
                chameleonSwitchSteps=random.nextInt(10, 16);
            }
            nextGravSteps--;
            if (nextGravSteps==0){
                board.gravity(nextGravDir);
                newGravityParameters();
            }
            board.print(player1);
            System.out.printf("Dir: %s in %d steps%n", nextGravDir.toString(), nextGravSteps);
            System.out.printf("Chameleons switch in %d steps%n%n%n", chameleonSwitchSteps);
            i++;
            winner=board.checkWin(player1, player2);
            current= current==player1 ? player2 : player1;
        } while (winner==null);
        return winner==player2;
    }

    /**
     * Configures the next gravity fall.
     */
    void newGravityParameters(){
        nextGravDir=Direction.values()[random.nextInt(0, 4)];
        nextGravSteps=random.nextInt(10,20);
    }

    void newChameleonSwitchSteps(){
        chameleonSwitchSteps=random.nextInt(10, 16);
    }

    void switchCurrent(){
        current= (current==player1) ? player2 : player1;
    }
}
