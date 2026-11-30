package View;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import Controller.Actions;

//The panel to enter the names of the players in the next game
public class NameInputPanel extends JPanel {
    private final JTextField name1;
    private final JTextField name2;
    private final JLabel feedbackMessage;

    public NameInputPanel(Actions actions){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(100, 20, 60, 20));

        feedbackMessage=new JLabel("");
        feedbackMessage.setForeground(Color.RED);

        JLabel firstPlayerLabel=new JLabel("Első játékos: ");
        JLabel secondPlayerLabel=new JLabel("Második játékos: ");
        firstPlayerLabel.setAlignmentX(CENTER_ALIGNMENT);
        secondPlayerLabel.setAlignmentX(CENTER_ALIGNMENT);
        name1=new JTextField(15);
        name2=new JTextField(15);
        name1.setAlignmentX(CENTER_ALIGNMENT);
        name2.setAlignmentX(CENTER_ALIGNMENT);

        JPanel firstRow=new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
        JPanel secondRow=new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));

        firstRow.add(firstPlayerLabel);
        firstRow.add(name1);
        secondRow.add(secondPlayerLabel);
        secondRow.add(name2);

        JButton continueButton=new JButton("Tovább");
        continueButton.addActionListener( e->actions.namesGiven(name1.getText(), name2.getText()) );

        JButton backToMenuButton=new JButton("Vissza a főmenübe");
        backToMenuButton.addActionListener( e->actions.toMenu() );

        JPanel buttonRow=new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonRow.add(continueButton);
        buttonRow.add(backToMenuButton);

        add(feedbackMessage);
        add(Box.createVerticalStrut(100));
        add(firstRow);
        add(secondRow);
        add(buttonRow);
    }

    /**
     * Sets the default appearenceof the panel
     */
    public void refresh() {
        feedbackMessage.setVisible(false);
        name1.setText("");
        name2.setText("");
    }

    /**
     * Displays the feedback message from Controller
     * @param message
     */
    public void showFeedback(String message) {
        feedbackMessage.setText(message);
        feedbackMessage.setVisible(true);
    }
}
