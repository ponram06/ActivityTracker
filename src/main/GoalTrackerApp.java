package main;

import gui.MainMenuFrame;
import javax.swing.*;
import java.awt.*;

/**
 * GoalTrackerApp is the main entry point of the application
 * Demonstrates: Main method, Exception Handling, Swing Look and Feel
 */
public class GoalTrackerApp {
    
    public static void main(String[] args) {
        // Set system look and feel for better appearance
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            System.out.println("Could not set look and feel: " + e.getMessage());
        }
        
        // Create and display the main application window
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    // Show splash screen
                    showSplashScreen();
                    
                    // Create and show main menu
                    MainMenuFrame mainFrame = new MainMenuFrame();
                    mainFrame.setVisible(true);
                    
                    System.out.println("Goal Tracker Application started successfully!");
                    
                } catch (Exception e) {
                    // Handle any startup errors
                    JOptionPane.showMessageDialog(null,
                        "Error starting Goal Tracker:\n" + e.getMessage(),
                        "Startup Error",
                        JOptionPane.ERROR_MESSAGE);
                    
                    System.err.println("Error starting application: " + e.getMessage());
                    e.printStackTrace();
                    System.exit(1);
                }
            }
        });
    }
    
    /**
     * Shows a simple splash screen when the application starts
     */
    private static void showSplashScreen() {
        try {
            // Create splash dialog
            JDialog splash = new JDialog();
            splash.setTitle("Goal Tracker");
            splash.setSize(400, 200);
            splash.setLocationRelativeTo(null);
            splash.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
            splash.setResizable(false);
            
            // Create splash content
            JPanel splashPanel = new JPanel();
            splashPanel.setLayout(new BoxLayout(splashPanel, BoxLayout.Y_AXIS));
            splashPanel.setBackground(new java.awt.Color(70, 130, 180));
            splashPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
            
            // Title
            JLabel titleLabel = new JLabel("🎯 GOAL TRACKER", JLabel.CENTER);
            titleLabel.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
            titleLabel.setForeground(java.awt.Color.WHITE);
            titleLabel.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
            
            // Subtitle
            JLabel subtitleLabel = new JLabel("Track Your Goals, Achieve Your Dreams", JLabel.CENTER);
            subtitleLabel.setFont(new java.awt.Font("Arial", java.awt.Font.ITALIC, 14));
            subtitleLabel.setForeground(java.awt.Color.WHITE);
            subtitleLabel.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
            
            // Loading label
            JLabel loadingLabel = new JLabel("Loading...", JLabel.CENTER);
            loadingLabel.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
            loadingLabel.setForeground(java.awt.Color.WHITE);
            loadingLabel.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
            
            // Add components to panel
            splashPanel.add(titleLabel);
            splashPanel.add(Box.createVerticalStrut(20));
            splashPanel.add(subtitleLabel);
            splashPanel.add(Box.createVerticalStrut(30));
            splashPanel.add(loadingLabel);
            
            splash.add(splashPanel);
            splash.setVisible(true);
            
            // Show splash for 2 seconds
            Thread.sleep(2000);
            
            splash.dispose();
            
        } catch (InterruptedException e) {
            System.out.println("Splash screen interrupted: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error showing splash screen: " + e.getMessage());
        }
    }
}
