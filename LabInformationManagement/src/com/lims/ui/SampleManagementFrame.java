package com.lims.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel; // Needed for the table
import java.awt.*; // Needed for BorderLayout
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SampleManagementFrame extends JFrame {

    // --- Table Components ---
    private JTable sampleTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane; // A scroll bar for the table

    // --- Form Components ---
    private JPanel formPanel;
    private JLabel idLabel, nameLabel, dateLabel;
    private JTextField idText, nameText, dateText;
    private JButton addButton, updateButton, deleteButton, closeButton;

    public SampleManagementFrame() {
        setTitle("LIMS - Sample Management");
        setSize(800, 600);
        // IMPORTANT: Use DISPOSE_ON_CLOSE
        // This closes only this window, not the whole application!
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        
        // Use a BorderLayout to arrange panels
        setLayout(new BorderLayout(10, 10)); // (h-gap, v-gap)

        // --- 1. Create the Table Model and Table ---
        
        // Define the column names
        String[] columnNames = {"Sample ID", "Patient Name", "Date Collected"};
        
        // Create the table model (which holds the data)
        tableModel = new DefaultTableModel(columnNames, 0); // 0 = no rows initially
        
        // Create the actual table
        sampleTable = new JTable(tableModel);
        
        // Put the table inside a JScrollPane (for scrolling)
        tableScrollPane = new JScrollPane(sampleTable);
        
        // Add some dummy data (you will get this from your database later)
        tableModel.addRow(new Object[]{"S001", "John Doe", "2025-10-28"});
        tableModel.addRow(new Object[]{"S002", "Jane Smith", "2025-10-29"});

        // --- 2. Create the Form Panel ---
        formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(5, 2, 10, 10)); // (rows, cols, h-gap, v-gap)
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding

        // Add form fields
        idLabel = new JLabel("Sample ID:");
        formPanel.add(idLabel);
        idText = new JTextField();
        formPanel.add(idText);

        nameLabel = new JLabel("Patient Name:");
        formPanel.add(nameLabel);
        nameText = new JTextField();
        formPanel.add(nameText);

        dateLabel = new JLabel("Date (YYYY-MM-DD):");
        formPanel.add(dateLabel);
        dateText = new JTextField();
        formPanel.add(dateText);

        // Add buttons
        addButton = new JButton("Add Sample");
        formPanel.add(addButton);
        
        updateButton = new JButton("Update Selected");
        formPanel.add(updateButton);
        
        deleteButton = new JButton("Delete Selected");
        formPanel.add(deleteButton);
        
        closeButton = new JButton("Close");
        formPanel.add(closeButton);

        // --- 3. Add Panels to the Frame ---
        add(tableScrollPane, BorderLayout.CENTER); // Add table to the center
        add(formPanel, BorderLayout.SOUTH); // Add form panel to the bottom

        // --- 4. Add Action Listeners for Buttons ---
        
        // Add a new row to the table
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = idText.getText();
                String name = nameText.getText();
                String date = dateText.getText();
                
                // TODO: Add validation (check if fields are empty)
                
                // Add data to the table model
                tableModel.addRow(new Object[]{id, name, date});
                
                // TODO: Save this data to your database (in your 'logic' package)
                
                // Clear the text fields
                idText.setText("");
                nameText.setText("");
                dateText.setText("");
            }
        });
        
        // Close this window
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Closes just this window
            }
        });
        
        // TODO: Add listeners for 'updateButton' and 'deleteButton'
    }
}