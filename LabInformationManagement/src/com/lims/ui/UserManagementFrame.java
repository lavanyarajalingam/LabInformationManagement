package com.lims.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserManagementFrame extends JFrame {

    // --- Table Components ---
    private JTable userTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;

    // --- Form Components ---
    private JPanel formPanel;
    private JLabel userLabel, passLabel, roleLabel;
    private JTextField userText;
    private JPasswordField passText;
    private JComboBox<String> roleComboBox; // Dropdown for roles
    private JButton addButton, deleteButton, closeButton;

    public UserManagementFrame() {
        setTitle("LIMS - User Management");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Closes only this window
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- 1. Create the Table ---
        String[] columnNames = {"User ID", "Username", "Role"};
        tableModel = new DefaultTableModel(columnNames, 0);
        userTable = new JTable(tableModel);
        tableScrollPane = new JScrollPane(userTable);

        // Add some dummy data
        tableModel.addRow(new Object[]{"U001", "admin", "Admin"});
        tableModel.addRow(new Object[]{"U002", "tech1", "Technician"});

        // --- 2. Create the Form Panel ---
        formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 2, 10, 10)); // 4 rows, 2 columns
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Username
        userLabel = new JLabel("Username:");
        formPanel.add(userLabel);
        userText = new JTextField();
        formPanel.add(userText);

        // Password
        passLabel = new JLabel("Password:");
        formPanel.add(passLabel);
        passText = new JPasswordField();
        formPanel.add(passText);

        // Role (Dropdown)
        roleLabel = new JLabel("Role:");
        formPanel.add(roleLabel);
        String[] roles = {"Admin", "Technician"};
        roleComboBox = new JComboBox<>(roles);
        formPanel.add(roleComboBox);

        // Buttons
        addButton = new JButton("Add User");
        formPanel.add(addButton);
        
        deleteButton = new JButton("Delete Selected User");
        formPanel.add(deleteButton);
        
        closeButton = new JButton("Close");
        formPanel.add(closeButton); // This will put it on the next row

        // --- 3. Add Panels to the Frame ---
        add(tableScrollPane, BorderLayout.CENTER);
        add(formPanel, BorderLayout.SOUTH);

        // --- 4. Add Action Listeners ---
        
        // Add a new user
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                String password = new String(passText.getPassword()); // (Don't store passwords like this in a real app!)
                String role = (String) roleComboBox.getSelectedItem();
                
                // (We'll just make up a User ID for now)
                String userId = "U" + (tableModel.getRowCount() + 100);
                
                tableModel.addRow(new Object[]{userId, username, role});
                
                // TODO: Save this to your database (and hash the password!)
                
                userText.setText("");
                passText.setText("");
            }
        });

        // Delete the selected user
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = userTable.getSelectedRow();
                
                Component panel = null;
				if (selectedRow >= 0) {
                    // Don't let them delete the main admin (as a safety check)
                    String username = (String) tableModel.getValueAt(selectedRow, 1);
                    if (username.equals("admin")) {
                        JOptionPane.showMessageDialog(panel, "Cannot delete the primary admin account.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    int choice = JOptionPane.showConfirmDialog(panel, 
                                    "Are you sure you want to delete this user?", 
                                    "Confirm Delete", 
                                    JOptionPane.YES_NO_OPTION);
                    
                    if (choice == JOptionPane.YES_OPTION) {
                        tableModel.removeRow(selectedRow);
                        // TODO: Delete user from database
                    }
                } else {
                    JOptionPane.showMessageDialog(panel, "Please select a user to delete.", "Error", JOptionPane.ERROR_MESSAGE);
                }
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