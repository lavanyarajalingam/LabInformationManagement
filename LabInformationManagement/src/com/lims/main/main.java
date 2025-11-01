package com.lims.main;

// Import the LoginFrame class from the ui package
import com.lims.ui.LoginFrame;

public class main {

    public static void main(String[] args) {
        
        // This is special code for Swing to make sure the UI runs safely
        // on its own thread.
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // 1. Create an instance of your login window
                LoginFrame loginFrame = new LoginFrame();
                
                // 2. Make the window visible
                loginFrame.setVisible(true);
            }
        });
    }
}