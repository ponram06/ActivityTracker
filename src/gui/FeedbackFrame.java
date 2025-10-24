package gui;

import model.Goal;
import services.GoalService;
import services.FeedbackSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * FeedbackFrame provides motivational feedback to users
 * Demonstrates: Swing GUI, Text Areas, Dynamic Content
 */
public class FeedbackFrame extends JFrame implements ActionListener {
    private GoalService goalService;
    private FeedbackSystem feedbackSystem;
    
    // GUI Components
    private JComboBox<String> goalComboBox;
    private JTextArea feedbackArea;
    private JButton getGoalFeedbackButton;
    private JButton getOverallFeedbackButton;
    private JButton getMotivationButton;
    private JButton closeButton;
    
    public FeedbackFrame(GoalService goalService, FeedbackSystem feedbackSystem) {
        this.goalService = goalService;
        this.feedbackSystem = feedbackSystem;
        
        initializeGUI();
        loadGoals();
        showWelcomeMessage();
    }
    
    private void initializeGUI() {
        // Set frame properties
        setTitle("Get Feedback & Motivation");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(138, 43, 226));
        JLabel titleLabel = new JLabel("💬 Feedback & Motivation", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        titlePanel.add(titleLabel);
        
        // Control panel
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());
        controlPanel.setBackground(new Color(240, 248, 255));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Select Goal for Specific Feedback"));
        
        goalComboBox = new JComboBox<>();
        goalComboBox.setFont(new Font("Arial", Font.PLAIN, 12));
        goalComboBox.setPreferredSize(new Dimension(200, 25));
        
        getGoalFeedbackButton = new JButton("📊 Goal Feedback");
        getGoalFeedbackButton.setFont(new Font("Arial", Font.BOLD, 11));
        getGoalFeedbackButton.setBackground(new Color(30, 144, 255));
        getGoalFeedbackButton.setForeground(Color.WHITE);
        getGoalFeedbackButton.setFocusPainted(false);
        getGoalFeedbackButton.addActionListener(this);
        
        controlPanel.add(new JLabel("Goal:"));
        controlPanel.add(goalComboBox);
        controlPanel.add(getGoalFeedbackButton);
        
        // Feedback display panel
        JPanel feedbackPanel = new JPanel();
        feedbackPanel.setLayout(new BorderLayout());
        feedbackPanel.setBorder(BorderFactory.createTitledBorder("Feedback & Motivation"));
        feedbackPanel.setBackground(new Color(240, 248, 255));
        
        feedbackArea = new JTextArea(12, 40);
        feedbackArea.setFont(new Font("Arial", Font.PLAIN, 13));
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);
        feedbackArea.setEditable(false);
        feedbackArea.setBackground(new Color(255, 255, 255));
        feedbackArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(feedbackArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        feedbackPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        getOverallFeedbackButton = new JButton("📈 Overall Progress");
        getOverallFeedbackButton.setFont(new Font("Arial", Font.BOLD, 12));
        getOverallFeedbackButton.setBackground(new Color(34, 139, 34));
        getOverallFeedbackButton.setForeground(Color.WHITE);
        getOverallFeedbackButton.setFocusPainted(false);
        getOverallFeedbackButton.addActionListener(this);
        
        getMotivationButton = new JButton("✨ Random Motivation");
        getMotivationButton.setFont(new Font("Arial", Font.BOLD, 12));
        getMotivationButton.setBackground(new Color(255, 140, 0));
        getMotivationButton.setForeground(Color.WHITE);
        getMotivationButton.setFocusPainted(false);
        getMotivationButton.addActionListener(this);
        
        closeButton = new JButton("❌ Close");
        closeButton.setFont(new Font("Arial", Font.BOLD, 12));
        closeButton.setBackground(new Color(220, 20, 60));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.addActionListener(this);
        
        buttonPanel.add(getOverallFeedbackButton);
        buttonPanel.add(getMotivationButton);
        buttonPanel.add(closeButton);
        
        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(controlPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(controlPanel, BorderLayout.NORTH);
        centerPanel.add(feedbackPanel, BorderLayout.CENTER);
        centerPanel.setBackground(new Color(240, 248, 255));
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame
        add(mainPanel);
    }
    
    private void loadGoals() {
        goalComboBox.removeAllItems();
        ArrayList<Goal> goals = goalService.getAllGoals();
        
        if (goals.isEmpty()) {
            goalComboBox.addItem("No goals available");
            getGoalFeedbackButton.setEnabled(false);
        } else {
            goalComboBox.addItem("-- Select a Goal --");
            for (Goal goal : goals) {
                goalComboBox.addItem(goal.getGoalName());
            }
            getGoalFeedbackButton.setEnabled(true);
        }
    }
    
    private void showWelcomeMessage() {
        feedbackArea.setText("🌟 Welcome to the Feedback & Motivation Center! 🌟\n\n" +
                            "Here you can:\n" +
                            "• Get specific feedback for individual goals\n" +
                            "• View your overall progress summary\n" +
                            "• Receive motivational quotes to keep you inspired\n\n" +
                            "Choose an option below to get started!");
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == getGoalFeedbackButton) {
            showGoalFeedback();
        } else if (e.getSource() == getOverallFeedbackButton) {
            showOverallFeedback();
        } else if (e.getSource() == getMotivationButton) {
            showMotivation();
        } else if (e.getSource() == closeButton) {
            dispose();
        }
    }
    
    private void showGoalFeedback() {
        String selectedGoalName = (String) goalComboBox.getSelectedItem();
        
        if (selectedGoalName == null || selectedGoalName.equals("-- Select a Goal --") || 
            selectedGoalName.equals("No goals available")) {
            feedbackArea.setText("❗ Please select a goal first to get specific feedback.");
            return;
        }
        
        Goal goal = goalService.getGoal(selectedGoalName);
        if (goal != null) {
            String feedback = feedbackSystem.getFeedbackForGoal(goal);
            
            StringBuilder detailedFeedback = new StringBuilder();
            detailedFeedback.append("🎯 GOAL FEEDBACK\n");
            detailedFeedback.append("=" + "=".repeat(30) + "\n\n");
            detailedFeedback.append(feedback);
            detailedFeedback.append("\n\n📋 GOAL DETAILS:\n");
            detailedFeedback.append("Category: ").append(goal.getCategory()).append("\n");
            detailedFeedback.append("Target: ").append(String.format("%.1f", goal.getTarget())).append("\n");
            detailedFeedback.append("Current Progress: ").append(String.format("%.1f", goal.getProgress())).append("\n");
            
            if (goal.isCompleted()) {
                detailedFeedback.append("\n🏆 CONGRATULATIONS! 🏆\n");
                detailedFeedback.append("You have successfully completed this goal!\n");
                detailedFeedback.append("Time to celebrate and set new challenges! 🎉");
            } else {
                double remaining = goal.getTarget() - goal.getProgress();
                detailedFeedback.append("Remaining: ").append(String.format("%.1f", remaining)).append("\n");
                detailedFeedback.append("\n💪 NEXT STEPS:\n");
                detailedFeedback.append("Keep pushing forward! Every small step counts towards your goal.");
            }
            
            feedbackArea.setText(detailedFeedback.toString());
        } else {
            feedbackArea.setText("❗ Error: Could not find the selected goal.");
        }
    }
    
    private void showOverallFeedback() {
        ArrayList<Goal> goals = goalService.getAllGoals();
        
        if (goals.isEmpty()) {
            feedbackArea.setText("📝 No goals found!\n\n" +
                              "Start your journey by adding some goals.\n" +
                              "Remember: A goal without a plan is just a wish! ✨");
            return;
        }
        
        int totalGoals = goalService.getTotalGoals();
        int completedGoals = goalService.getCompletedGoals();
        double averageProgress = goalService.getAverageProgress();
        
        String overallFeedback = feedbackSystem.getOverallEncouragement(averageProgress, totalGoals, completedGoals);
        
        StringBuilder detailedReport = new StringBuilder();
        detailedReport.append("📊 OVERALL PROGRESS REPORT\n");
        detailedReport.append("=" + "=".repeat(35) + "\n\n");
        detailedReport.append(overallFeedback);
        
        // Add category breakdown
        detailedReport.append("\n\n📋 CATEGORY BREAKDOWN:\n");
        java.util.Map<String, Integer> categoryCount = new java.util.HashMap<>();
        for (Goal goal : goals) {
            String category = goal.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        
        for (java.util.Map.Entry<String, Integer> entry : categoryCount.entrySet()) {
            detailedReport.append("• ").append(entry.getKey()).append(": ").append(entry.getValue()).append(" goals\n");
        }
        
        // Add motivational tip
        detailedReport.append("\n💡 TIP OF THE DAY:\n");
        detailedReport.append(feedbackSystem.getGeneralMotivation());
        
        feedbackArea.setText(detailedReport.toString());
    }
    
    private void showMotivation() {
        String motivation = feedbackSystem.getGeneralMotivation();
        
        StringBuilder motivationMessage = new StringBuilder();
        motivationMessage.append("✨ DAILY MOTIVATION ✨\n");
        motivationMessage.append("=" + "=".repeat(25) + "\n\n");
        motivationMessage.append("🌟 ").append(motivation).append(" 🌟\n\n");
        motivationMessage.append("Remember:\n");
        motivationMessage.append("• Success is a journey, not a destination\n");
        motivationMessage.append("• Every expert was once a beginner\n");
        motivationMessage.append("• Progress, not perfection, is the goal\n");
        motivationMessage.append("• You are capable of amazing things!\n\n");
        motivationMessage.append("Keep going! Your future self will thank you! 💪");
        
        feedbackArea.setText(motivationMessage.toString());
    }
}
