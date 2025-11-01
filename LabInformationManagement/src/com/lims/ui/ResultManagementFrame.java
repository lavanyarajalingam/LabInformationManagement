package com.lims.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate; // To get the current date

public class ResultManagementFrame extends JFrame {

    // --- Table Components ---
    private JTable resultTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;

    // --- Form Components ---
    private JPanel formPanel;
    private JLabel sampleIdLabel, testIdLabel, resultLabel;
    private JTextField sampleIdText, resultText;
    private JComboBox<String> testIdComboBox; // A dropdown for tests
    private JButton saveButton, closeButton;

    public ResultManagementFrame() {
        setTitle("LIMS - Result Management");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Closes only this window
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- 1. Create the Table ---
        String[] columnNames = {"Result ID", "Sample ID", "Test Name", "Result", "Date Recorded"};
        tableModel = new DefaultTableModel(columnNames, 0);
        resultTable = new JTable(tableModel);
        tableScrollPane = new JScrollPane(resultTable);

        // Add some dummy data
        tableModel.addRow(new Object[]{"R001", "S001", "Complete Blood Count", "WBC: 5.2", "2025-10-29"});
        tableModel.addRow(new Object[]{"R002", "S002", "Glucose (Fasting)", "98 mg/dL", "2025-10-29"});

        // --- 2. Create the Form Panel ---
        formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 2, 10, 10)); // 4 rows, 2 columns
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Sample ID
        sampleIdLabel = new JLabel("Sample ID:");
        formPanel.add(sampleIdLabel);
        sampleIdText = new JTextField();
        formPanel.add(sampleIdText);
        
        // Test ID (using a dropdown)
        testIdLabel = new JLabel("Test:");
        formPanel.add(testIdLabel);
        // Create an array of available tests (from your TestManagement screen)
        String[] availableTests = {"T001 - Complete Blood Count", "T002 - Glucose (Fasting)"};
        testIdComboBox = new JComboBox<>(availableTests);
        formPanel.add(testIdComboBox);

        // Result Value
        resultLabel = new JLabel("Result Value:");
        formPanel.add(resultLabel);
        resultText = new JTextField();
        formPanel.add(resultText);

        // Buttons
        saveButton = new JButton("Save Result");
        formPanel.add(saveButton);
        
        closeButton = new JButton("Close");
        formPanel.add(closeButton);

        // --- 3. Add Panels to the Frame ---
        add(tableScrollPane, BorderLayout.CENTER);
        add(formPanel, BorderLayout.SOUTH);

        // --- 4. Add Action Listeners ---
        
        // Save a new result
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sampleId = sampleIdText.getText();
                String selectedTest = (String) testIdComboBox.getSelectedItem();
                String result = resultText.getText();
                String date = LocalDate.now().toString(); // Get today's date
                
                // (We'll just make up a Result ID for now)
                String resultId = "R" + (tableModel.getRowCount() + 100); 

                // Add data to the table
                tableModel.addRow(new Object[]{resultId, sampleId, selectedTest, result, date});
                
                // TODO: Save this to your database
                
                // Clear the fields
                sampleIdText.setText("");
                resultText.setText("");
            }
        });
        
        // Close this window
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
}