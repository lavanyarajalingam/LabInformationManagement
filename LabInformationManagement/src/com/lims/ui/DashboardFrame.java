package com.lims.ui;

import javax.swing.*;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * DashboardFrame is the main menu of the LIMS application.
 * It appears after a successful login.
 */
public class DashboardFrame extends JFrame {

    private JPanel panel;
    private JButton manageSamplesButton;
    private JButton manageTestsButton;
    private JButton manageResultsButton;
    private JButton generateReportButton;
    private JButton manageUsersButton;
    private JButton logoutButton;

    public DashboardFrame() {
        setTitle("LIMS - Main Dashboard");
        setSize(800, 600); // Make it bigger than the login window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exit app if this window closes
        setLocationRelativeTo(null); // Center on screen

        // --- Set up the Panel ---
        panel = new JPanel();
        // Use a 3x2 grid layout for the buttons
        panel.setLayout(new GridLayout(3, 2, 20, 20)); // (rows, cols, h-gap, v-gap)
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Add padding
        add(panel);

        // --- 1. Manage Samples Button ---
        manageSamplesButton = new JButton("Manage Samples");
        manageSamplesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	// Open the SampleManagementFrame
            	SampleManagementFrame sampleFrame = new SampleManagementFrame();
            	sampleFrame.setVisible(true);
            }
        });
        panel.add(manageSamplesButton);

        // --- 2. Manage Tests Button ---
        manageTestsButton = new JButton("Manage Tests");
        manageTestsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	// Open the TestManagementFrame
            	TestManagementFrame testFrame = new TestManagementFrame();
            	testFrame.setVisible(true);
            }
        });
        panel.add(manageTestsButton);

        // --- 3. Manage Results Button ---
        manageResultsButton = new JButton("Manage Results");
        manageResultsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	// Open the ResultManagementFrame
            	ResultManagementFrame resultFrame = new ResultManagementFrame();
            	resultFrame.setVisible(true);
            }
        });
        panel.add(manageResultsButton);

        // --- 4. Generate Reports Button ---
        generateReportButton = new JButton("Generate Reports");
        generateReportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	// Open the ReportGenerationFrame
            	ReportGenerationFrame reportFrame = new ReportGenerationFrame();
            	reportFrame.setVisible(true);
            }
        });
        panel.add(generateReportButton);
        
        // --- 5. Manage Users Button ---
        manageUsersButton = new JButton("Manage Users (Admin)");
        manageUsersButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	// Open the UserManagementFrame
            	UserManagementFrame userFrame = new UserManagementFrame();
            	userFrame.setVisible(true);
            }
        });
        panel.add(manageUsersButton);
        
        // --- 6. Logout Button ---
        logoutButton = new JButton("Logout");
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Close this dashboard
                dispose();
                // Open the Login frame again
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
            }
        });
        panel.add(logoutButton);
    }
}