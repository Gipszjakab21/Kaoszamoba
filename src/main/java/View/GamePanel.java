package View;

import javax.swing.JButton;
import javax.swing.JPanel;

import Controller.Actions;

public class GamePanel extends JPanel {

    public GamePanel(Actions actions){
        JButton menuButton=new JButton("Vissza a menübe");
        menuButton.addActionListener(
            e->actions.toMenu()
        );

        add(menuButton);
    }
}
