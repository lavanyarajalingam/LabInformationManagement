package com.lims.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TestManagementFrame extends JFrame {

    // --- Table Components ---
    private JTable testTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;

    // --- Form Components ---
    private JPanel formPanel;
    private JLabel testIdLabel, testNameLabel, costLabel;
    private JTextField testIdText, testNameText, costText;
    private JButton addButton, closeButton;

    public TestManagementFrame() {
        setTitle("LIMS - Test Management");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Closes only this window
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- 1. Create the Table ---
        String[] columnNames = {"Test ID", "Test Name", "Cost ($)"};
        tableModel = new DefaultTableModel(columnNames, 0);
        testTable = new JTable(tableModel);
        tableScrollPane = new JScrollPane(testTable);

        // Add some dummy data
        tableModel.addRow(new Object[]{"T001", "Complete Blood Count", "15.00"});
        tableModel.addRow(new Object[]{"T002", "Glucose (Fasting)", "10.50"});

        // --- 2. Create the Form Panel ---
        formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 2, 10, 10)); // 4 rows, 2 columns
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add form fields
        testIdLabel = new JLabel("Test ID:");
        formPanel.add(testIdLabel);
        testIdText = new JTextField();
        formPanel.add(testIdText);

        testNameLabel = new JLabel("Test Name:");
        formPanel.add(testNameLabel);
        testNameText = new JTextField();
        formPanel.add(testNameText);

        costLabel = new JLabel("Cost ($):");
        formPanel.add(costLabel);
        costText = new JTextField();
        formPanel.add(costText);

        // Add buttons
        addButton = new JButton("Add Test");
        formPanel.add(addButton);
        
        closeButton = new JButton("Close");
        formPanel.add(closeButton);

        // --- 3. Add Panels to the Frame ---
        add(tableScrollPane, BorderLayout.CENTER); // Table in the middle
        add(formPanel, BorderLayout.SOUTH); // Form at the bottom

        // --- 4. Add Action Listeners ---
        
        // Add a new test to the table
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = testIdText.getText();
                String name = testNameText.getText();
                String cost = costText.getText();
                
                // TODO: Add validation
                
                tableModel.addRow(new Object[]{id, name, cost});
                
                // TODO: Save this to your database
                
                // Clear the text fields
                testIdText.setText("");
                testNameText.setText("");
                costText.setText("");
            }
        });
        
        // Close this window
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Closes just this window
            }
        });
    }
}