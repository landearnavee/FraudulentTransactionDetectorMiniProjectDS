package ui;

import javax.swing.JFrame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Dashboard extends JFrame{

    private JTextField senderField;
    private JTextField receiverField;
    private JTextField amountField;

    private JButton analyzeButton;
    
    public Dashboard()
    {
        setTitle("Fraudulent Transaction Detector");
        setSize(900,650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        setVisible(true);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        add(inputPanel);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx=0;
        gbc.gridy=0;

        inputPanel.add(new JLabel("Sender"),gbc);

        senderField = new JTextField(20);

        gbc.gridx = 1;
        gbc.gridy = 0;

        inputPanel.add(senderField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;

        inputPanel.add(new JLabel("Receiver"), gbc);

        receiverField = new JTextField(20);

        gbc.gridx = 1;
        gbc.gridy = 1;

        inputPanel.add(receiverField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;

        inputPanel.add(new JLabel("Amount"), gbc);

        amountField = new JTextField(20);

        gbc.gridx = 1;
        gbc.gridy = 2;

        inputPanel.add(amountField, gbc);

        analyzeButton = new JButton("Analyze Transaction");

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;

        inputPanel.add(analyzeButton, gbc);


    }
}
