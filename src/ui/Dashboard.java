package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import manager.FraudDetector;
import model.Alert;
import model.Transaction;

public class Dashboard extends JFrame
{
    // Input fields
    private JTextField senderField;
    private JTextField receiverField;
    private JTextField amountField;

    // Analyze button
    private JButton analyzeButton;

    // Transaction table
    private JTable transactionTable;
    private DefaultTableModel transactionTableModel;

    // Alert table
    private JTable alertTable;
    private DefaultTableModel alertTableModel;

    // Statistics labels
    private JLabel totalTransactionsLabel;
    private JLabel totalAlertsLabel;

    // Fraud detection engine
    private FraudDetector detector;

    // Time formatter
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

    public Dashboard()
    {
        // Initialize fraud detector
        detector = new FraudDetector(600000);

        // Configure application window
        setTitle("Fraudulent Transaction Detector");
        setSize(900,650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        setLayout(new BorderLayout());

        // =========================
        // Input Panel
        // =========================

        JPanel inputPanel = new JPanel(new GridBagLayout());
        add(inputPanel, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Sender label
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Sender"), gbc);

        // Sender input field
        senderField = new JTextField(20);
        gbc.gridx = 1;
        inputPanel.add(senderField, gbc);

        // Receiver label
        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("Receiver"), gbc);

        // Receiver input field
        receiverField = new JTextField(20);
        gbc.gridx = 1;
        inputPanel.add(receiverField, gbc);

        // Amount label
        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(new JLabel("Amount"), gbc);

        // Amount input field
        amountField = new JTextField(20);
        gbc.gridx = 1;
        inputPanel.add(amountField, gbc);

        // Analyze transaction button
        analyzeButton = new JButton("Analyze Transaction");
        analyzeButton.addActionListener(e -> addTransaction());

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;

        inputPanel.add(analyzeButton, gbc);

        // =========================
        // Transaction Table
        // =========================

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
        transactionTable.setRowHeight(25);
        transactionTable.getTableHeader().setReorderingAllowed(false);
        transactionTable.setFillsViewportHeight(true);

        JScrollPane tableScrollPane =
                new JScrollPane(transactionTable);

        // Display transaction status using colors
        transactionTable.getColumnModel()
                .getColumn(5)
                .setCellRenderer(new DefaultTableCellRenderer()
        {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column)
            {
                Component c =
                        super.getTableCellRendererComponent(
                                table,
                                value,
                                isSelected,
                                hasFocus,
                                row,
                                column);

                if(value.equals("SAFE"))
                {
                    // Green for safe transactions
                    c.setForeground(new Color(0,128,0));
                }
                else
                {
                    // Red for flagged transactions
                    c.setForeground(Color.RED);
                }

                return c;
            }
        });

        // =========================
        // Alert Table
        // =========================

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
        alertTable.setRowHeight(25);
        alertTable.getTableHeader().setReorderingAllowed(false);
        alertTable.setFillsViewportHeight(true);

        JScrollPane alertScrollPane =
                new JScrollPane(alertTable);

        // =========================
        // Statistics Panel
        // =========================

        totalTransactionsLabel =
                new JLabel("Total Transactions : 0");

        totalAlertsLabel =
                new JLabel("Alerts Generated : 0");

        JPanel statsPanel = new JPanel();
        statsPanel.add(totalTransactionsLabel);
        statsPanel.add(totalAlertsLabel);
        add(statsPanel, BorderLayout.SOUTH);

        // =========================
        // Center Panel
        // =========================

        JPanel centerPanel = new JPanel(new GridBagLayout());

        GridBagConstraints centerGbc = new GridBagConstraints();
        centerGbc.insets = new Insets(10,10,10,10);
        centerGbc.fill = GridBagConstraints.BOTH;
        centerGbc.weightx = 1;

        // Statistics panel
        centerGbc.gridx = 0;
        centerGbc.gridy = 0;
        centerGbc.weighty = 0;
        centerPanel.add(statsPanel, centerGbc);

        // Transaction history title
        centerGbc.gridy = 1;
        centerPanel.add(new JLabel("Transaction History"), centerGbc);

        // Transaction table
        centerGbc.gridy = 2;
        centerGbc.weighty = 0.6;
        centerPanel.add(tableScrollPane, centerGbc);

        // Alert title
        centerGbc.gridy = 3;
        centerGbc.weighty = 0;
        centerPanel.add(new JLabel("Alerts"), centerGbc);

        // Alert table
        centerGbc.gridy = 4;
        centerGbc.weighty = 0.4;
        centerPanel.add(alertScrollPane, centerGbc);

        // Add center panel to frame
        add(centerPanel, BorderLayout.CENTER);

        refreshTransactionTable();
        refreshAlertTable();
        refreshStatistics();
        
        // Display the application window
        setVisible(true);
    }
    
        // Reads the input, validates it and sends the transaction to the fraud detector
    private void addTransaction()
    {
        // Read input values
        String from = senderField.getText().trim();
        String to = receiverField.getText().trim();
        String amountText = amountField.getText().trim();

        // Validate empty fields
        if(from.isEmpty() || to.isEmpty() || amountText.isEmpty())
        {
            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields."
            );
            return;
        }

        double amount;

        // Validate amount
        try
        {
            amount = Double.parseDouble(amountText);
        }
        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(
                    this,
                    "Amount must be a valid number."
            );
            return;
        }

        // Create transaction object
        Transaction tx = new Transaction(
                from,
                to,
                amount,
                System.currentTimeMillis());

        // Process transaction
        detector.addTransaction(tx);

        // Refresh dashboard
        refreshTransactionTable();
        refreshAlertTable();
        refreshStatistics();

        // Clear input fields
        senderField.setText("");
        receiverField.setText("");
        amountField.setText("");

        // Move cursor back to sender field
        senderField.requestFocus();
    }


    // Refreshes the transaction history table
    private void refreshTransactionTable()
    {
        // Clear existing rows
        transactionTableModel.setRowCount(0);

        // Add every transaction to the table
        for(Transaction tx : detector.getTransactionHistory())
        {
            // Determine transaction status
            String status;

            if(tx.getAlerts().isEmpty())
            {
                status = "SAFE";
            }
            else
            {
                status = "FLAGGED";
            }

            // Insert transaction into table
            transactionTableModel.addRow(
                    new Object[]
                    {
                        tx.getId(),
                        tx.getFrom(),
                        tx.getTo(),
                        tx.getAmount(),
                        timeFormat.format(tx.getTimestamp()),
                        status
                    });
        }
    }


    // Refreshes the alerts table
    private void refreshAlertTable()
    {
        // Clear existing rows
        alertTableModel.setRowCount(0);

        // Add every alert to the table
        for(Alert alert : detector.getAlerts())
        {
            alertTableModel.addRow(
                    new Object[]
                    {
                        alert.getTransaction().getId(),
                        alert.getType(),
                        alert.getMessage(),
                        timeFormat.format(alert.getTime())
                    });
        }
    }


    // Updates dashboard statistics
    private void refreshStatistics()
    {
        totalTransactionsLabel.setText(
                "Total Transactions : "
                        + detector.getTransactionHistory().size());

        totalAlertsLabel.setText(
                "Alerts Generated : "
                        + detector.getAlerts().size());
    }

}