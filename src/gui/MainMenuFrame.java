package gui;

import services.GoalService;
import services.FeedbackSystem;
import services.ReportGenerator;
import threads.MotivationThread;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * MainMenuFrame is the main window of the application
 * Demonstrates: Swing GUI, Event Handling, Inheritance
 */
public class MainMenuFrame extends JFrame implements ActionListener {
    private GoalService goalService;
    private FeedbackSystem feedbackSystem;
    private ReportGenerator reportGenerator;
    private MotivationThread motivationThread;
    
    // GUI Components
    private JButton addGoalButton;
    private JButton viewGoalsButton;
    private JButton updateProgressButton;
    private JButton getFeedbackButton;
    private JButton generateReportButton;
    private JButton exitButton;
    private JLabel titleLabel;
    private JLabel statusLabel;
    
    public MainMenuFrame() {
        // Initialize services
        goalService = new GoalService();
        feedbackSystem = new FeedbackSystem();
        reportGenerator = new ReportGenerator();
        motivationThread = new MotivationThread();
        
        // Initialize GUI
        initializeGUI();
        
        // Start motivation thread
        motivationThread.start();
    }
    
    private void initializeGUI() {
        // Set frame properties
        setTitle("Goal Tracker - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180));
        titleLabel = new JLabel("GOAL TRACKER", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        titlePanel.add(titleLabel);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(6, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        // Create buttons
        addGoalButton = createStyledButton("+ Add New Goal", new Color(34, 139, 34));
        viewGoalsButton = createStyledButton("View Goals", new Color(30, 144, 255));
        updateProgressButton = createStyledButton("Update Progress", new Color(255, 140, 0));
        getFeedbackButton = createStyledButton("Get Feedback", new Color(138, 43, 226));
        generateReportButton = createStyledButton("Generate Report", new Color(220, 20, 60));
        exitButton = createStyledButton("Exit", new Color(105, 105, 105));
        
        // Add action listeners
        addGoalButton.addActionListener(this);
        viewGoalsButton.addActionListener(this);
        updateProgressButton.addActionListener(this);
        getFeedbackButton.addActionListener(this);
        generateReportButton.addActionListener(this);
        exitButton.addActionListener(this);
        
        // Add buttons to panel
        buttonPanel.add(addGoalButton);
        buttonPanel.add(viewGoalsButton);
        buttonPanel.add(updateProgressButton);
        buttonPanel.add(getFeedbackButton);
        buttonPanel.add(generateReportButton);
        buttonPanel.add(exitButton);
        
        // Status panel
        JPanel statusPanel = new JPanel();
        statusPanel.setBackground(new Color(240, 248, 255));
        statusLabel = new JLabel("Welcome to Goal Tracker! Start by adding a goal.", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        statusLabel.setForeground(new Color(105, 105, 105));
        statusPanel.add(statusLabel);
        
        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(statusPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame
        add(mainPanel);
        
        // Update status
        updateStatusLabel();
    }
    
    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(250, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });
        
        return button;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == addGoalButton) {
                new AddGoalFrame(goalService, this).setVisible(true);
            } else if (e.getSource() == viewGoalsButton) {
                new ViewGoalsFrame(goalService).setVisible(true);
            } else if (e.getSource() == updateProgressButton) {
                new UpdateProgressFrame(goalService, this).setVisible(true);
            } else if (e.getSource() == getFeedbackButton) {
                new FeedbackFrame(goalService, feedbackSystem).setVisible(true);
            } else if (e.getSource() == generateReportButton) {
                new ReportFrame(goalService, reportGenerator).setVisible(true);
            } else if (e.getSource() == exitButton) {
                exitApplication();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error: " + ex.getMessage(), 
                "Application Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Update status label with current statistics
    public void updateStatusLabel() {
        int totalGoals = goalService.getTotalGoals();
        int completedGoals = goalService.getCompletedGoals();
        
        if (totalGoals == 0) {
            statusLabel.setText("No goals yet. Start by adding your first goal!");
        } else {
            statusLabel.setText(String.format("Goals: %d total, %d completed (%.1f%% completion rate)", 
                              totalGoals, completedGoals, (double)completedGoals/totalGoals*100));
        }
    }
    
    private void exitApplication() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit Goal Tracker?",
            "Exit Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (choice == JOptionPane.YES_OPTION) {
            // Stop motivation thread
            if (motivationThread != null && motivationThread.isRunning()) {
                motivationThread.stopMotivation();
            }
            
            // Show goodbye message
            JOptionPane.showMessageDialog(this, 
                "Thank you for using Goal Tracker! Keep pursuing your goals! 🌟", 
                "Goodbye", 
                JOptionPane.INFORMATION_MESSAGE);
            
            System.exit(0);
        }
    }
}
