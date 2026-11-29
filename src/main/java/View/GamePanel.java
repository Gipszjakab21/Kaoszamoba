package View;

import javax.swing.JButton;
import javax.swing.JPanel;

import Controller.Actions;

public class GamePanel extends JPanel {
    int SIZE;
    JButton[][] grid;

    public GamePanel(Actions actions){
        SIZE=actions.getGridSize();

        JButton menuButton=new JButton("Vissza a menübe");
        menuButton.addActionListener(
            e->actions.toMenu()
        );

        add(menuButton);
    }
}
