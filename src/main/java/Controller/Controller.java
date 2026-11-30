package Controller;

import static Model.PieceType.ANCHOR;
import static Model.PieceType.BLINDSPOT;
import static Model.PieceType.CHAMELEON;
import static Model.PieceType.CONCRETE;
import static Model.PieceType.SIMPLE;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.BlockingDeque;

import Model.Anchor;
import Model.Army;
import Model.Chameleon;
import Model.Concrete;
import Model.GameArchive;
import Model.Leaderboard;
import Model.Leaderboard.LeaderboardRecord;
import Model.Piece;
import Model.PieceType;
import Model.Player;
import Model.Simple;
import View.MainFrame;

public class Controller implements Actions {
    private final GameArchive archive;
    private final Leaderboard leaderboard;
    private Army defaultArmy;
    private MainFrame mf;
    private Game currentGame;

    public Controller(GameArchive archive, Army defaultArmy){
        this.archive=archive;
        this.leaderboard=new Leaderboard(archive);
        this.defaultArmy=defaultArmy;
    }

    public void start(){
        mf=new MainFrame(this); //the third parameter is the interface side of Controller
        mf.setVisible(true);
    }

    @Override
    public void toMenu(){
        mf.showPanel("MENU");
    }

    @Override
    public void toLeaderBoard(){
        mf.showPanel("LEADERBOARD");
    }

    @Override
    public void toArmy(){
        mf.showPanel("ARMY");
    }

    @Override
    public Army getDefArmy(){
        return defaultArmy;
    }

    @Override
    public List<LeaderboardRecord> getLeaderboard(){
        leaderboard.build();
        return leaderboard.getLeaderboard();
    }

    @Override
    public void saveDefArmy(Army newArmy){
        defaultArmy=newArmy;
    }

    @Override
    public void loadArmy(String fileName){
        try {
            defaultArmy.load(new File("configs/"+fileName+".txt"));
            mf.refreshPanel("ARMY");
            mf.armyPanelIOFeedback(true);
        } catch (IOException _) {
            mf.armyPanelIOFeedback(false);
        }
    }

    @Override
    public void saveConfig(String fileName, Army armyToSave){
        try {
            armyToSave.save(new File("configs/"+fileName+".txt"));
            mf.armyPanelIOFeedback(true);
        } catch (IOException _) {
            mf.armyPanelIOFeedback(false);
        }
    }

    @Override
    public void toNameInput(){
        mf.showPanel("NAMEINPUT");
    }

    @Override
    public void namesGiven(String name1, String name2) {
        if (name1.equals("") || name2.equals(""))
            mf.nameInputPanelFeedback("A nevek nem lehetnek üresek.");
        else if (name1.equals(name2))
            mf.nameInputPanelFeedback("A két név nem egyezhet meg.");
        else {
            initGame(name1, name2);
            mf.showPanel("GAME");
        }
    }

    public void initGame(String name1, String name2){
        currentGame=new Game(new Player(name1, new Army(defaultArmy)), new Player(name2, new Army(defaultArmy)));
    }

    @Override
    public Piece[][] getBoardState(){
        return currentGame.board.getBoard();
    }

    @Override
    public Player getPlayer1(){
        return currentGame.player1;
    }

    @Override
    public void placeOn(int row, int column, PieceType p1SelectedType, PieceType p2SelectedType){
        if (currentGame.board.occupied(row, column)){
            return;
        }

        PieceType type= currentGame.current==currentGame.player1 ? p1SelectedType : p2SelectedType;

        if (type==SIMPLE){
            currentGame.board.place(row, column, pieceMaker(currentGame.current, type));
            mf.refreshPanel("GAME");
            currentGame.switchCurrent();
        }
        //If it is a special piece
        else if (!currentGame.current.usePiece(type)){ //If the player is out of this piece
            mf.GamePanelFeedback("Kifogytál ebből a bábuból!");
        } else{ //If the player still has this piece

            if (type.equals(BLINDSPOT)){
                currentGame.current.addBlindspot(row, column);
            } else {
            currentGame.board.place(row, column, pieceMaker(currentGame.current, type));
            }

            mf.refreshPanel("GAME");
            currentGame.switchCurrent();
        }
    }

    private Piece pieceMaker(Player player, PieceType type){
        Piece newPiece;
        switch (type){
            case SIMPLE -> newPiece=new Simple(player);
            case ANCHOR -> newPiece=new Anchor(player);
            case CONCRETE -> newPiece=new Concrete(player);
            case CHAMELEON -> newPiece=new Chameleon(player);
            default -> newPiece=null; //This should never run
        }
        return newPiece;
    }

    public static void main(){
        GameArchive archive=new GameArchive();
        try {
            archive.loadArchive(new File("archive.txt"));
        } catch (IOException _) {
            System.out.println("Error while loading in the game archive.");
        }

        Army defArmy=new Army(2,2,2,2);
        try {
            defArmy.load(new File("configs/defArmyConfig.txt"));
        } catch (IOException _) {
            System.out.println("Error while loading in the default army configuration.");
        }

        Controller c=new Controller(archive, defArmy);
        c.start();
    }
}
