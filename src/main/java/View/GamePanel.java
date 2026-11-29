package View;

import javax.swing.JButton;
import javax.swing.JPanel;

import Controller.Actions;
import Model.Board;

public class GamePanel extends JPanel {
    int SIZE;
    JButton[][] grid;

    public GamePanel(Actions actions){
        SIZE=Board.getSIZE();

        JButton menuButton=new JButton("Vissza a menübe");
        menuButton.addActionListener(
            e->actions.toMenu()
        );

        add(menuButton);
    }
}
