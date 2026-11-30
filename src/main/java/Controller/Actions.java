package Controller;

import java.util.List;

import Model.Army;
import Model.Leaderboard.LeaderboardRecord;
import Model.Piece;
import Model.PieceType;
import Model.Player;

//An interface to Model to request acions or data from Controller
public interface Actions {
    /**
     * Go to Menupanel
     */
    public void toMenu();

    /**
     * Go to LeaderboardPanel
     */
    public void toLeaderBoard();

    /**
     * Go to ArmyPanel
     */
    public void toArmy();

    /**
     * Go to NameInputPanel
     */
    public void toNameInput();

    /**
     * Get the current default army
     * @return
     */
    public Army getDefArmy();

    /**
     * Get the list of the top 10 (or less) players from the archive
     * @return
     */
    public List<LeaderboardRecord> getLeaderboard();

    /**
     * Sets the current default army
     * @param newArmy the new army to be the default
     */
    public void setDefArmy(Army newArmy);

    /**
     * Replaces the current default army with the given config
     * @param fileName The army config file to load
     */
    public void loadArmy(String fileName);

    /**
     * Creates a config file from the given army
     * @param fileName The name of the config to create
     * @param armyToSave
     */
    public void saveConfig(String fileName, Army armyToSave);

    /**
     * Checks if the names given in NameInputPanel are acceptable and if they are, starts a new game
     * @param name1
     * @param name2
     */
    public void namesGiven(String name1, String name2);

    /**
     * Returns the current game's board in a format GamePanel can display
     * @return
     */
    public Piece[][] getBoardState();

    /**
     * Returns player1 of the current game
     * @return
     */
    public Player getPlayer1();

    /**
     * Processes the attempt to place a piece. If it is valid, places it, and calls chameleon switching, gravity and win checker
     * @param row 
     * @param column
     * @param p1SelectedType The selected piece type of player1
     * @param p2SelectedType The selected type of player2
     */
    public void placeOn(int row, int column, PieceType p1SelectedType, PieceType p2SelectedType);

    /**
     * Reveals the blinspots of the given player
     * @param playerNum 1->player1, 2->player2
     */
    public void revealBlindspots(int playerNum);

    /**
     * Gets ready for the end of the program's run (e.g. save the archive)
     */
    public void onExit();
}
