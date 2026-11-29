package Controller;

import java.util.List;

import Model.Army;
import Model.Leaderboard.LeaderboardRecord;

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
}
