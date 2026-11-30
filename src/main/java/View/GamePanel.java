package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import Controller.Actions;
import Model.Board;
import Model.Piece;
import Model.PieceType;
import Model.Player;

//The panel for the amoeba game
public class GamePanel extends JPanel {
    private final Actions actions;
    private  final int SIZE; //The length of a row in the grid
    private final JButton[][] buttonGrid; //the grid of buttons acting as fields
    private final JComboBox p1TypeSelector; //Used to set the type of piece player1 wants to place
    private final JComboBox p2TypeSelector; //Used to set the type of piece player2 wants to place
    private final JLabel feedback; //Displays the feedback from Controller (e.g. the winner)
    private final JLabel gravityInfo; //Displays when and in which direction the gravity will act

    public GamePanel(Actions actions){
        this.actions=actions;
        SIZE=Board.getSIZE();

        setLayout(new BorderLayout());

        buttonGrid=new JButton[SIZE][SIZE];

        feedback=new JLabel();
        feedback.setHorizontalAlignment(SwingConstants.CENTER);
        feedback.setFont(feedback.getFont().deriveFont(25f));
        feedback.setForeground(new Color(0, 160, 0));

        gravityInfo=new JLabel();
        gravityInfo.setHorizontalAlignment(SwingConstants.CENTER);
        gravityInfo.setFont(gravityInfo.getFont().deriveFont(40f));

        JPanel infoPanel=new JPanel(new GridLayout(2, 1));
        infoPanel.add(feedback);
        infoPanel.add(gravityInfo);

        Object[] pieceTypes=PieceType.values();
        p1TypeSelector=new JComboBox<>(pieceTypes);
        p2TypeSelector=new JComboBox<>(pieceTypes);

        JButton p1revealBlindspots=new JButton("Vakfoltok felfedése");
        JButton p2revealBlindspots=new JButton("Vakfoltok felfedése");
        p1revealBlindspots.addActionListener( e->actions.revealBlindspots(1) );
        p2revealBlindspots.addActionListener( e->actions.revealBlindspots(2) );

        JPanel p1Panel=new JPanel(new GridLayout(2,1));
        JPanel p2Panel=new JPanel(new GridLayout(2,1));
        p1Panel.add(p1TypeSelector);
        p1Panel.add(p1revealBlindspots);
        p2Panel.add(p2TypeSelector);
        p2Panel.add(p2revealBlindspots);

        JPanel grid=new JPanel(new GridLayout(SIZE, SIZE));
        //initializing the grid's buttons, adding them to the panel and adding the ActionListeners
        for (int i=0; i<SIZE; i++){
            for (int j=0; j<SIZE; j++){
                int row=i;
                int column=j;
                buttonGrid[i][j]=new JButton();
                buttonGrid[i][j].setPreferredSize(new Dimension(40,40));
                buttonGrid[i][j].addActionListener( e->actions.placeOn(row, column, (PieceType)p1TypeSelector.getSelectedItem(), (PieceType)p2TypeSelector.getSelectedItem()) );
                grid.add(buttonGrid[i][j]);
            }
        }

        JPanel gridWrapper=new JPanel(new GridBagLayout());
        gridWrapper.add(grid);

        JButton menuButton=new JButton("Vissza a menübe");
        menuButton.setPreferredSize(new Dimension(40, 20));
        menuButton.addActionListener(
            e->actions.toMenu()
        );

        add(infoPanel, BorderLayout.NORTH);
        add(gridWrapper, BorderLayout.CENTER);
        add(menuButton, BorderLayout.SOUTH);
        add(p1Panel, BorderLayout.WEST);
        add(p2Panel, BorderLayout.EAST);
    }

    /**
     * Syncs the view to match the actual game state (e.g. board)
     */
    public void refresh() {
        gravityInfo.setText("");
        feedback.setVisible(false);
        p1TypeSelector.setSelectedIndex(0);
        p2TypeSelector.setSelectedIndex(0);
        Piece[][] boardState=actions.getBoardState();
        Player p1=actions.getPlayer1();
        for (int i=0; i<SIZE; i++){
            for (int j=0; j<SIZE; j++){
                if (boardState[i][j]==null){
                    buttonGrid[i][j].setText("");
                }
                else {
                    //setting the text of the button
                    switch (boardState[i][j].getType()){
                        case SIMPLE -> buttonGrid[i][j].setText("EGY");
                        case ANCHOR -> buttonGrid[i][j].setText("VAS");
                        case CONCRETE -> buttonGrid[i][j].setText("BET");
                        case CHAMELEON -> buttonGrid[i][j].setText("KAM");
                        case BLINDSPOT -> buttonGrid[i][j].setText("VAK");
                        default -> buttonGrid[i][j].setText("VAK");
                    }
                    //setting the color of the button
                    if (boardState[i][j].getOwner()==p1)
                        buttonGrid[i][j].setForeground(Color.RED);
                    else
                        buttonGrid[i][j].setForeground(Color.BLUE);
                }
            }
        }
    }

    /**
     * Displays the feedback from Controller (e.g. if someone won)
     * @param message To be displayed
     */
    public void feedback(String message) {
        feedback.setText(message);
        feedback.setVisible(true);
    }

    /**
     * Displays when and in which direction the gravity will act
     * @param message A string containing this information
     */
    public void displayGravityInfo(String message){
        gravityInfo.setText(message);
    }
}
