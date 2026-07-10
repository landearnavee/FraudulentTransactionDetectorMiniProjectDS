package ui;

import javax.swing.JFrame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import manager.FraudDetector;
import model.Alert;
import model.Transaction;

public class Dashboard extends JFrame{

    private JTextField senderField;
    private JTextField receiverField;
    private JTextField amountField;

    private JButton analyzeButton;
    private JTable transactionTable;

    private DefaultTableModel transactionTableModel;

    private FraudDetector detector;


    private JTable alertTable;

    private DefaultTableModel alertTableModel;

    public Dashboard()
    {
        detector = new FraudDetector(600000);

        setTitle("Fraudulent Transaction Detector");
        setSize(900,650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        add(inputPanel, BorderLayout.NORTH);
        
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
        analyzeButton.addActionListener(e -> addTransaction());

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;

        inputPanel.add(analyzeButton, gbc);

        String[] columns =
        {
            "ID",
            "Sender",
            "Receiver",
            "Amount",
            "Time",
            "Status"
        };
        transactionTableModel = new DefaultTableModel(columns,0)
        {
            @Override
            public boolean isCellEditable(int row,int column)
            {
                return false;
            }
        };

        transactionTable = new JTable(transactionTableModel);

        JScrollPane tableScrollPane = new JScrollPane(transactionTable);

        String[] alertColumns =
        {
            "Transaction ID",
            "Alert Type",
            "Message",
            "Time"
        };

        alertTableModel = new DefaultTableModel(alertColumns,0)
        {
            @Override
            public boolean isCellEditable(int row,int column)
            {
                return false;
            }
        };

        alertTable = new JTable(alertTableModel);
        JScrollPane alertScrollPane = new JScrollPane(alertTable);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridBagLayout());

        GridBagConstraints centerGbc = new GridBagConstraints();
        centerGbc.insets = new Insets(10,10,10,10);
        centerGbc.fill = GridBagConstraints.BOTH;
        centerGbc.weightx = 1;

        centerGbc.gridx = 0;
        centerGbc.gridy = 0;

        centerPanel.add(new JLabel("Transaction History"), centerGbc);

        centerGbc.gridy = 1;
        centerGbc.weighty = 0.6;

        centerPanel.add(tableScrollPane, centerGbc);

        centerGbc.gridy = 2;
        centerGbc.weighty = 0;

        centerPanel.add(new JLabel("Alerts"), centerGbc);

        centerGbc.gridy = 3;
        centerGbc.weighty = 0.4;

        centerPanel.add(alertScrollPane, centerGbc);

        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void addTransaction()
    {
        String from = senderField.getText();

        String to = receiverField.getText();

        String amountText = amountField.getText();

        if(from.isEmpty() || to.isEmpty() || amountText.isEmpty())
        {
            JOptionPane.showMessageDialog(this,"Please fill all fields.");

            return;
        }

        double amount;

        try
        {
            amount = Double.parseDouble(amountText);
        }
        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this,"Amount must be a number.");

            return;
        }

        Transaction tx = new Transaction(from,to,amount,System.currentTimeMillis());

        detector.addTransaction(tx);

        refreshTransactionTable();
        refreshAlertTable();
        senderField.setText("");
        receiverField.setText("");
        amountField.setText("");
        senderField.requestFocus();
    }
    
    
    private void refreshTransactionTable()
    {
        transactionTableModel.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");

        for(Transaction tx :
        detector.getTransactionHistory())
        {
            String status;

            if(tx.getAlerts().isEmpty())
            {
                status = "SAFE";
            }
            else
            {
                status = "FLAGGED";
            }
            transactionTableModel.addRow(
            new Object[]
            {
                tx.getId(),
                tx.getFrom(),
                tx.getTo(),
                tx.getAmount(),
                sdf.format(tx.getTimestamp()),
                status
            });
        }
    }

    private void refreshAlertTable()
    {
        alertTableModel.setRowCount(0);

        for(Alert alert : detector.getAlerts())
        {
            alertTableModel.addRow(
            new Object[]
            {
                alert.getTransaction().getId(),
                alert.getType(),
                alert.getMessage(),
                new java.util.Date(alert.getTime())
            });
        }
    }
}
