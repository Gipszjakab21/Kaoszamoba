package Controller;

import static Model.PieceType.BLINDSPOT;
import static Model.PieceType.SIMPLE;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.swing.JOptionPane;

import Model.Anchor;
import Model.Army;
import Model.Chameleon;
import Model.Concrete;
import Model.Coordinate;
import Model.GameArchive;
import Model.GameArchive.GameRecord;
import Model.Leaderboard;
import Model.Leaderboard.LeaderboardRecord;
import Model.Piece;
import Model.PieceType;
import Model.Player;
import Model.Simple;
import View.MainFrame;

//The class connecting Model and View. It has the standard main function
public class Controller implements Actions {
    private final GameArchive archive; //The Archive that stores game history
    private final Leaderboard leaderboard; //The Leaderboard to handle records and calculate the top 10 players
    private Army defaultArmy; //The army used in new games
    private MainFrame mf; //The window
    private Game currentGame; //The current game when in GamePanel

    public Controller(GameArchive archive, Army defaultArmy){
        this.archive=archive;
        this.leaderboard=new Leaderboard(archive);
        this.defaultArmy=defaultArmy;
    }

    /**
     * Builds the window
     */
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
    public void setDefArmy(Army newArmy){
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
            startGame(name1, name2);
        }
    }

    /**
     * Sets currentGame to a new game with given names
     * @param name1 Name of player1
     * @param name2 Name of player2
     */
    public void startGame(String name1, String name2){
        currentGame=new Game(new Player(name1, new Army(defaultArmy)), new Player(name2, new Army(defaultArmy)));
        mf.showPanel("GAME");
        mf.displayGravityInfo(currentGame.nextGravSteps, currentGame.nextGravDir);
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
    public void placeOn(int row, int column, PieceType p1SelectedType, PieceType p2SelectedType) {
        if (currentGame.board.occupied(row, column) || !currentGame.running){
            return;
        }

        PieceType type= currentGame.current==currentGame.player1 ? p1SelectedType : p2SelectedType;

        if (type==SIMPLE){
            currentGame.board.place(row, column, pieceMaker(currentGame.current, type));
        }

        //If it is a special piece
        else if (!currentGame.current.usePiece(type)){ //If the player is out of this piece
            mf.GamePanelFeedback("Kifogytál ebből a bábuból!");
            return;
        } else{ //If the player still has this piece

            if (type.equals(BLINDSPOT)){
                currentGame.current.addBlindspot(row, column);
            } else {
            currentGame.board.place(row, column, pieceMaker(currentGame.current, type));
            }
        }

        //So there was a placement
        handleChameleons();

        handleGravity();

        currentGame.switchCurrent();
        mf.refreshPanel("GAME");
        Player winner=currentGame.board.checkWin(currentGame.player1, currentGame.player2);

        if (winner!=null)
            someoneWon(winner);
        else
            mf.displayGravityInfo(currentGame.nextGravSteps, currentGame.nextGravDir);
    }

    /**
     * Instantiates a new piece
     * @param player The owner of the new piece
     * @param type The type of the new piece
     * @return The new piece
     */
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

    @Override
    public void revealBlindspots(int playerNum) {
        if (!currentGame.running)
            return;

        Player playerWhoClicked= (playerNum==1) ? currentGame.player1 : currentGame.player2;
        if (currentGame.current==playerWhoClicked){
            for (Coordinate bs : currentGame.current.emptyBlindspots()){
                currentGame.board.place(bs.getRow(), bs.getColumn(), pieceMaker(currentGame.current, SIMPLE));
            }

            mf.refreshPanel("GAME");

            Player winner=currentGame.board.checkWin(currentGame.player1, currentGame.player2);

            if (winner!=null)
                someoneWon(winner);
            else
                mf.displayGravityInfo(currentGame.nextGravSteps, currentGame.nextGravDir);
        }
    }

    /**
     * Handles the end of a game
     * @param winner The player who won
     */
    public void someoneWon(Player winner) {
        currentGame.running=false;
        archive.addRecord(new GameRecord(currentGame.player1.getName(), currentGame.player2.getName(), LocalDate.now(), winner==currentGame.player2));
        mf.GamePanelFeedback(winner.getName()+" nyert!");
    }

    /**
     * Checks whether the Chameleons should switch owners, if they do, switches them
     */
    public void handleChameleons(){
        currentGame.chameleonSwitchSteps--;
        if (currentGame.chameleonSwitchSteps==0){
            currentGame.board.chameleonSwitch(currentGame.player1, currentGame.player2);
            currentGame.newChameleonSwitchSteps();
        }
    }

    /**
     * Checks if gravity should act, if it does, starts gravity
     */
    public void handleGravity() {
        currentGame.nextGravSteps--;
        if (currentGame.nextGravSteps==0){
            currentGame.board.gravity(currentGame.nextGravDir);
            currentGame.newGravityParameters();
        }
    }

    @Override
    public void onExit() {
        try {
            archive.saveArchive();
        } catch (IOException _) {
            //
        }
        mf.dispose();
        System.exit(0);
    }

    /**
     * The standard main
     */
    public static void main(){
        GameArchive archive=new GameArchive();
        try {
            archive.loadArchive(new File("archive.txt"));
        } catch (IOException _) {
            JOptionPane.showMessageDialog(null, "Nem sikerült betölteni az archívumot. Kilépéskor új, alapértelmezett archívum készül!");
        }

        Army defArmy=new Army(2,2,2,2);
        try {
            defArmy.load(new File("configs/defArmyConfig.txt"));
        } catch (IOException _) {
            JOptionPane.showMessageDialog(null, "Nem sikerült betölteni az alapértelmezett seregkonfigurációt! Érdemes sajátot beállítani, és későbbi használatra elmenteni!");

        }

        Controller c=new Controller(archive, defArmy);
        c.start();
    }
}
