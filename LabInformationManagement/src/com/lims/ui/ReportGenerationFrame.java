package com.lims.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReportGenerationFrame extends JFrame {

    // --- Components ---
    private JPanel optionsPanel;
    private JComboBox<String> reportTypeComboBox;
    private JButton generateButton;
    private JTextArea reportTextArea; // To display the report
    private JScrollPane scrollPane; // To make the text area scrollable

    public ReportGenerationFrame() {
        setTitle("LIMS - Report Generation");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Closes only this window
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- 1. Create the Options Panel (at the TOP) ---
        optionsPanel = new JPanel();
        optionsPanel.setLayout(new FlowLayout(FlowLayout.LEFT)); // Arrange left-to-right
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create a dropdown for report types
        String[] reportTypes = {"Select a report...", "1. All Samples Report", "2. All Tests Report", "3. All Results Report"};
        reportTypeComboBox = new JComboBox<>(reportTypes);
        optionsPanel.add(reportTypeComboBox);

        // Create the "Generate" button
        generateButton = new JButton("Generate Report");
        optionsPanel.add(generateButton);

        // --- 2. Create the Text Area (in the CENTER) ---
        reportTextArea = new JTextArea();
        reportTextArea.setEditable(false); // Make it read-only
        reportTextArea.setFont(new Font("Monospaced", Font.PLAIN, 12)); // Use a clear font
        scrollPane = new JScrollPane(reportTextArea); // Add scrolling

        // --- 3. Add Panels to the Frame ---
        add(optionsPanel, BorderLayout.NORTH); // Options at the top
        add(scrollPane, BorderLayout.CENTER); // Text area in the center

        // --- 4. Add Action Listener for the Button ---
        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = reportTypeComboBox.getSelectedIndex();
                
                // Clear the previous report
                reportTextArea.setText("");
                
                // Generate the report based on selection
                switch (selectedIndex) {
                    case 0: // "Select a report..."
                        reportTextArea.setText("Please select a valid report type.");
                        break;
                    case 1: // "All Samples Report"
                        generateSamplesReport();
                        break;
                    case 2: // "All Tests Report"
                        generateTestsReport();
                        break;
                    case 3: // "All Results Report"
                        generateResultsReport();
                        break;
                }
            }
        });
    }

    // --- Dummy Report Generation Methods ---
    // (Later, these will get real data from your logic/database classes)

    private void generateSamplesReport() {
        reportTextArea.append("--- ALL SAMPLES REPORT ---\n");
        reportTextArea.append("Date Generated: " + java.time.LocalDate.now() + "\n");
        reportTextArea.append("===================================================\n\n");
        reportTextArea.append(String.format("%-10s %-20s %-15s\n", "Sample ID", "Patient Name", "Date Collected"));
        reportTextArea.append("---------------------------------------------------\n");
        // Dummy Data (you would get this from your database)
        reportTextArea.append(String.format("%-10s %-20s %-15s\n", "S001", "John Doe", "2025-10-28"));
        reportTextArea.append(String.format("%-10s %-20s %-15s\n", "S002", "Jane Smith", "2025-10-29"));
    }

    private void generateTestsReport() {
        reportTextArea.append("--- ALL TESTS REPORT ---\n");
        reportTextArea.append("Date Generated: " + java.time.LocalDate.now() + "\n");
        reportTextArea.append("===================================================\n\n");
        reportTextArea.append(String.format("%-10s %-25s %-10s\n", "Test ID", "Test Name", "Cost ($)"));
        reportTextArea.append("---------------------------------------------------\n");
        // Dummy Data
        reportTextArea.append(String.format("%-10s %-25s %-10s\n", "T001", "Complete Blood Count", "15.00"));
        reportTextArea.append(String.format("%-10s %-25s %-10s\n", "T002", "Glucose (Fasting)", "10.50"));
    }

    private void generateResultsReport() {
        reportTextArea.append("--- ALL RESULTS REPORT ---\n");
        reportTextArea.append("Date Generated: " + java.time.LocalDate.now() + "\n");
        reportTextArea.append("===================================================\n\n");
        reportTextArea.append(String.format("%-10s %-10s %-20s %-15s\n", "Result ID", "Sample ID", "Test", "Result"));
        reportTextArea.append("---------------------------------------------------\n");
        // Dummy Data
        reportTextArea.append(String.format("%-10s %-10s %-20s %-15s\n", "R001", "S001", "Blood Count", "WBC: 5.2"));
        reportTextArea.append(String.format("%-10s %-10s %-20s %-15s\n", "R002", "S002", "Glucose", "98 mg/dL"));
    }
}