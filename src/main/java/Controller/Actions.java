package Controller;

import java.util.List;

import Model.Army;
import Model.Leaderboard.LeaderboardRecord;
import Model.Piece;
import Model.PieceType;
import Model.Player;

public interface Actions {
    public void toMenu();
    public void toLeaderBoard();
    public void toArmy();
    public void toNameInput();
    public Army getDefArmy();
    public List<LeaderboardRecord> getLeaderboard();
    public void saveDefArmy(Army newArmy);
    public void loadArmy(String fileName);
    public void saveConfig(String fileName, Army armyToSave);
    public void namesGiven(String name1, String name2);
    public Piece[][] getBoardState();
    public Player getPlayer1();
    public void placeOn(int row, int column, PieceType p1SelectedType, PieceType p2SelectedType);
    public void revealBlindspots(int playerNum);
    public void onExit();
}
