package Controller;

import java.util.Random;


import Model.Board;
import Model.Direction;
import Model.PieceType;
import Model.Player;


/**
 * Manages a game
 * Some attributes and methods are package-visibility for the Controller class
 */
public class Game {
    boolean running; //Whether the game is still running or it is finished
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

    /**
     * Configures the parameters of the next gravity fall.
     */
    void newGravityParameters(){
        nextGravDir=Direction.values()[random.nextInt(0, 4)];
        nextGravSteps=random.nextInt(10,20);
    }

    /**
     * Configures when the next Chameleon switch will be
     */
    void newChameleonSwitchSteps(){
        chameleonSwitchSteps=random.nextInt(10, 16);
    }

    /**
     * Switches the current player
     */
    void switchCurrent(){
        current= (current==player1) ? player2 : player1;
    }
}
