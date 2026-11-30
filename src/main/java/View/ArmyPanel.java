package View;

import static Model.PieceType.ANCHOR;
import static Model.PieceType.BLINDSPOT;
import static Model.PieceType.CHAMELEON;
import static Model.PieceType.CONCRETE;

import java.awt.Color;
import java.awt.FlowLayout;
import java.util.Map;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;

import Controller.Actions;
import Model.Army;
import Model.PieceType;

//The panel for configuring the army
public class ArmyPanel extends JPanel {
    private final Actions actions;
    private final JSpinner anchorSpinner; //Used to set the amount of Anchors
    private final JSpinner concreteSpinner; //Used to set the amount of Concretes
    private final JSpinner chameleonSpinner; //Used to set the amount of Chameleons
    private final JSpinner blindspotSpinner; //Used to set the amount of Blindspots
    private final JTextField inputFileName; //Used to give the name of the config file to load
    private final JTextField outputFileName; //Used to give the name of the config file to save
    private final JLabel IOFeedback; //Displays whether the IO was successful or not

    public ArmyPanel(Actions actions){
        this.actions=actions;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(50, 60, 50, 60));

        anchorSpinner=new JSpinner(new SpinnerNumberModel(0, 0, Integer.MAX_VALUE, 1));
        concreteSpinner=new JSpinner(new SpinnerNumberModel(0, 0, Integer.MAX_VALUE, 1));
        chameleonSpinner=new JSpinner(new SpinnerNumberModel(0, 0, Integer.MAX_VALUE, 1));
        blindspotSpinner=new JSpinner(new SpinnerNumberModel(0, 0, Integer.MAX_VALUE, 1));

        JLabel anchorLabel=new JLabel("Vasmacska: ");
        JLabel concreteLabel=new JLabel("Betontömb: ");
        JLabel chameleonLabel=new JLabel("Kaméleon ");
        JLabel blindspotLabel=new JLabel("Vakfolt: ");

        JButton menuButton=new JButton("Vissza a menübe");
        menuButton.addActionListener(
            e->{
                actions.setDefArmy(new Army((int)anchorSpinner.getValue(), (int)concreteSpinner.getValue(), (int)chameleonSpinner.getValue(), (int)blindspotSpinner.getValue()));
                actions.toMenu();
            }
        );
        menuButton.setAlignmentX(CENTER_ALIGNMENT);

        inputFileName=new JTextField(15);
        outputFileName=new JTextField(15);
        JLabel txtLabel1=new JLabel(".txt");
        JLabel txtLabel2=new JLabel(".txt");
        JButton loadButton=new JButton("Betöltés");
        JButton saveButton=new JButton("Mentés");
        loadButton.addActionListener(
            e->actions.loadArmy(inputFileName.getText())
        );
        saveButton.addActionListener(
            e->actions.saveConfig(outputFileName.getText(), new Army((int)anchorSpinner.getValue(), (int)concreteSpinner.getValue(), (int)chameleonSpinner.getValue(), (int)blindspotSpinner.getValue()))
        );

        JPanel loadRow=new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
        loadRow.setAlignmentX(CENTER_ALIGNMENT);
        loadRow.add(inputFileName);
        loadRow.add(txtLabel1);
        loadRow.add(loadButton);

        JPanel saveRow=new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
        saveRow.setAlignmentX(CENTER_ALIGNMENT);
        saveRow.add(outputFileName);
        saveRow.add(txtLabel2);
        saveRow.add(saveButton);

        IOFeedback=new JLabel();

        add(IOFeedback);
        add(Box.createVerticalStrut(50));
        add(anchorLabel);
        add(anchorSpinner);
        add(concreteLabel);
        add(concreteSpinner);
        add(chameleonLabel);
        add(chameleonSpinner);
        add(blindspotLabel);
        add(blindspotSpinner);
        add(Box.createVerticalStrut(50));
        add(loadRow);
        add(Box.createVerticalStrut(50));
        add(saveRow);
        add(menuButton);
    }

    //Refreshes the panel
    public void refresh(){
        IOFeedback.setVisible(false);
        Map<PieceType, Integer> pieces=actions.getDefArmy().getPieceMap();
        anchorSpinner.setValue(pieces.get(ANCHOR));
        concreteSpinner.setValue(pieces.get(CONCRETE));
        chameleonSpinner.setValue(pieces.get(CHAMELEON));
        blindspotSpinner.setValue(pieces.get(BLINDSPOT));

        inputFileName.setText("");
        outputFileName.setText("");
    }

    /**
     * Displays the IO feedback
     * @param success Whether the IO was succesful or not
     */
    public void showIOFeedback(boolean success){
        if (success){
            IOFeedback.setText("Sikeres művelet");
            IOFeedback.setForeground(Color.GREEN);
        }
        else{
            IOFeedback.setText("Sikertelen művelet - Hiba történt");
            IOFeedback.setForeground(Color.RED);
        }
        IOFeedback.setVisible(true);
    }
}
