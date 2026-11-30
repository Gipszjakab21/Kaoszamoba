package View;

import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import Controller.Actions;
import Model.Direction;

//The Window everything appears in
public class MainFrame extends JFrame {
    private final CardLayout cardLayout=new CardLayout(); //The layout to swap panels
    private final JPanel panelDeck=new JPanel(cardLayout); //Contains the panels to switch between (e.g. MenuPanel, ArmyPanel)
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
            //Gets ready to end the program
            @Override
            public void windowClosing(WindowEvent e) {
                actions.onExit();
            }
        });
        setSize(1000, 1000);
        setLocationRelativeTo(null);

        this.actions=actions;
        
        JMenuBar menuBar=new JMenuBar();
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT, -17, 0));
        JMenuItem gameRules=new JMenuItem("Játékszabályok");
        gameRules.addActionListener( e->JOptionPane.showMessageDialog(this,
        "A részletes játékszabályzat elérhető a projekt Github repository-jában.\nLátogasson el a https://github.com/Gipszjakab21/Kaoszamoba linkre!"
        ) );
        JMenuItem projectInfo=new JMenuItem("A projektről");
        projectInfo.addActionListener( e->JOptionPane.showMessageDialog(this, 
        "Az alkalmazást 2026 őszén készítettem A programozás alapjai 3. tantárgy házi feladataként.\nNem minősül hivatalos licensznek, de szabadon felhasználható, módosítható, terjeszthető."
        ) );
        JMenuItem supportMe=new JMenuItem("Támogatás");
        supportMe.addActionListener( e->JOptionPane.showMessageDialog(this, 
        "Minden nekem szánt, önkéntesen felajánlott pénzbeli jutalmat fordítsanak jótékony célra!\nTegyük együtt jobb hellyé a világot!"
        ) );
        JMenuItem specialThanks=new JMenuItem("Köszönetnyilvánítás");
        specialThanks.addActionListener( e->JOptionPane.showMessageDialog(this, "Ez a játék nem jöhetett volna létre, ha nincs az a rengeteg támogatás, amit a munka bő egy hónapjában kaptam.\nKöszönöm az inspirációt a Fixtelenség alkotójának, zseni a csávó!\nHálával tartozom Dr. Goldschmidt Balázsnak, aki bevezetett a Java programozás végtelenül izgalmas nyúlüregébe.\nAz internet népének a felhalmozott tudásért. Ó, csodálatos technológia!\nInnen is üdvözlöm szeretett laptopomat, a további közös kalandokra!\nDe a legnagyobb hálával Neked tartozom, Kedves Játékos! Köszönöm, hogy játszottál a játékommal!") );
        menuBar.add(gameRules);
        menuBar.add(projectInfo);
        menuBar.add(supportMe);
        menuBar.add(specialThanks);
        setJMenuBar(menuBar);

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

    /**
     * Refreshes the given panel
     * @param nameOfPanel The panel to be refreshed
     */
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

    /**
     * Displays the given panel
     * @param nameOfPanel The panel to be displayed
     */
    public void showPanel(String nameOfPanel){
        refreshPanel(nameOfPanel);
        cardLayout.show(panelDeck, nameOfPanel);
    }

    /**
     * Passes IO feedback to ArmyPanel
     * @param success Whether the IO was successful or not
     */
    public void armyPanelIOFeedback(boolean success){
        armyPanel.showIOFeedback(success);
    }

    /**
     * Passes feedback to NameInputPanel
     * @param message A string of the feedback
     */
    public void nameInputPanelFeedback(String message){
        nameInputPanel.showFeedback(message);
    }

    /**
     * Passes feedback to NameInputPanel
     * @param message A string of the feedback
     */
    public void GamePanelFeedback(String message) {
        gamePanel.feedback(message);
    }

    /**
     * Passes the gravity info to GamePanel
     * @param nextGravSteps The number of steps until gravity acts
     * @param nextGravDir The direction of gravity
     */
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