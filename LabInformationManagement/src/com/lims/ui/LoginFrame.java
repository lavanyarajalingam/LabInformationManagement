package com.lims.ui;

// Import all the necessary Swing components
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

// Import the event handling classes
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * LoginFrame represents the main login window for the LIMS application.
 * It extends JFrame, meaning it is a window.
 */
public class LoginFrame extends JFrame {

    // Declare all the UI components
    private JPanel panel;
    private JLabel userLabel, passLabel;
    private JTextField userText;
    private JPasswordField passText;
    private JButton loginButton;

    /**
     * Constructor for the LoginFrame.
     * This method sets up the entire UI for the login window.
     */
    public LoginFrame() {
        
        // --- 1. Set up the Window (JFrame) ---
        setTitle("LIMS - Login");
        setSize(400, 300); // Set window width and height
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close app when 'X' is clicked
        setLocationRelativeTo(null); // Center the window on the screen
        setResizable(false); // Prevent the user from resizing

        // --- 2. Set up the Panel (JPanel) ---
        panel = new JPanel();
        panel.setLayout(null); // We use null layout for absolute positioning
        add(panel); // Add the panel to the window

        // --- 3. Create and Add Components ---
        
        // Username Label
        userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 50, 80, 25); // (x, y, width, height)
        panel.add(userLabel);

        // Username Text Field
        userText = new JTextField(20);
        userText.setBounds(150, 50, 165, 25);
        panel.add(userText);

        // Password Label
        passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 80, 25);
        panel.add(passLabel);

        // Password Text Field
        passText = new JPasswordField(20);
        passText.setBounds(150, 100, 165, 25);
        panel.add(passText);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(150, 150, 80, 25);
        panel.add(loginButton);

        // --- 4. Add Event Listener for the Button ---
        
        // This code will run when the 'loginButton' is clicked
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the text from the fields
                String username = userText.getText();
                String password = new String(passText.getPassword());

                // Simple check (later, this will call your 'com.lims.logic' package)
                if (username.equals("admin") && password.equals("123")) {
                    
                    // Show a success message
                    JOptionPane.showMessageDialog(panel, "Login Successful!");
                    
                    // Close this login window
                    dispose(); 
                    
                 // Open the main dashboard window here
                    DashboardFrame dashboard = new DashboardFrame();
                    dashboard.setVisible(true);
                    
                } else {
                    
                    // Show an error message
                    JOptionPane.showMessageDialog(panel, "Invalid Username or Password", "Login Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}