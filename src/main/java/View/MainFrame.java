package View;

import java.awt.CardLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;

import Controller.Actions;
import Model.Army;
import Model.Direction;
import Model.GameArchive;

public class MainFrame extends JFrame {
    private final CardLayout cardLayout=new CardLayout();
    private final JPanel panelDeck=new JPanel(cardLayout);
    private final Actions actions;

    private final MenuPanel menuPanel;
    private final NameInputPanel nameInputPanel;
    private final GamePanel gamePanel;
    private final LeaderboardPanel leaderboardPanel;
    private final ArmyPanel armyPanel;

    public MainFrame(Actions actions){
        super("Nemnewtoni Káoszamőba");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                actions.onExit();
                dispose();
                System.exit(0);
            }
        });
        setSize(1000, 1000);
        setLocationRelativeTo(null);

        this.actions=actions;        

        menuPanel=new MenuPanel(actions);

        nameInputPanel=new NameInputPanel(actions);

        gamePanel=new GamePanel(actions);

        leaderboardPanel=new LeaderboardPanel(actions);

        armyPanel=new ArmyPanel(actions);

        panelDeck.add(menuPanel, "MENU");
        panelDeck.add(nameInputPanel, "NAMEINPUT");
        panelDeck.add(gamePanel, "GAME");
        panelDeck.add(leaderboardPanel, "LEADERBOARD");
        panelDeck.add(armyPanel, "ARMY");

        setContentPane(panelDeck);
        showPanel("MENU");
    }

    public void refreshPanel(String nameOfPanel){
        if (nameOfPanel.equals("LEADERBOARD"))
            leaderboardPanel.refresh(actions.getLeaderboard());
        else if (nameOfPanel.equals("ARMY"))
            armyPanel.refresh();
        else if (nameOfPanel.equals("NAMEINPUT"))
            nameInputPanel.refresh();
        else if (nameOfPanel.equals("GAME"))
            gamePanel.refresh();
    }

    public void showPanel(String nameOfPanel){
        refreshPanel(nameOfPanel);
        cardLayout.show(panelDeck, nameOfPanel);
    }

    public void armyPanelIOFeedback(boolean success){
        armyPanel.showIOFeedback(success);
    }

    public void nameInputPanelFeedback(String message){
        nameInputPanel.showFeedback(message);
    }

    public void GamePanelFeedback(String message) {
        gamePanel.feedback(message);
    }

    public void displayGravityInfo(int nextGravSteps, Direction nextGravDir){
        String dir;
        switch (nextGravDir){
            case UP -> dir="felfelé";
            case DOWN -> dir="lefelé";
            case RIGHT -> dir="jobbra";
            case LEFT -> dir="balra";
            default -> dir="";
        }
        gamePanel.displayGravityInfo(nextGravSteps+" múlva "+dir+" hat a gravitáció");
    }
}