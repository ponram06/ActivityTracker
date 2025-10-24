package gui;

import model.Goal;
import services.GoalService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * UpdateProgressFrame allows users to update goal progress
 * Demonstrates: Swing GUI, ComboBox, Input Validation
 */
public class UpdateProgressFrame extends JFrame implements ActionListener {
    private GoalService goalService;
    private MainMenuFrame parentFrame;
    
    // GUI Components
    private JComboBox<String> goalComboBox;
    private JTextField progressField;
    private JLabel currentProgressLabel;
    private JProgressBar progressBar;
    private JButton updateButton;
    private JButton cancelButton;
    private JLabel targetLabel;
    
    public UpdateProgressFrame(GoalService goalService, MainMenuFrame parentFrame) {
        this.goalService = goalService;
        this.parentFrame = parentFrame;
        
        initializeGUI();
        loadGoals();
    }
    
    private void initializeGUI() {
        // Set frame properties
        setTitle("Update Goal Progress");
        setSize(450, 350);
        setLocationRelativeTo(parentFrame);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(255, 140, 0));
        JLabel titleLabel = new JLabel("📈 Update Progress", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        titlePanel.add(titleLabel);
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Goal selection
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Select Goal:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        goalComboBox = new JComboBox<>();
        goalComboBox.setFont(new Font("Arial", Font.PLAIN, 12));
        goalComboBox.addActionListener(this);
        formPanel.add(goalComboBox, gbc);
        
        // Target label
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Target:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        targetLabel = new JLabel("Select a goal first");
        targetLabel.setFont(new Font("Arial", Font.BOLD, 12));
        targetLabel.setForeground(new Color(70, 130, 180));
        formPanel.add(targetLabel, gbc);
        
        // Current progress
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Current Progress:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        currentProgressLabel = new JLabel("Select a goal first");
        currentProgressLabel.setFont(new Font("Arial", Font.BOLD, 12));
        currentProgressLabel.setForeground(new Color(34, 139, 34));
        formPanel.add(currentProgressLabel, gbc);
        
        // Progress bar
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("0%");
        progressBar.setForeground(new Color(34, 139, 34));
        formPanel.add(progressBar, gbc);
        
        // New progress
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("New Progress:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        progressField = new JTextField(15);
        progressField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(progressField, gbc);
        
        // Help label
        gbc.gridx = 1; gbc.gridy = 5;
        JLabel helpLabel = new JLabel("<html><i>Enter progress value (e.g., 75 for 75% or 25 for 25 units)</i></html>");
        helpLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        helpLabel.setForeground(new Color(105, 105, 105));
        formPanel.add(helpLabel, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        updateButton = new JButton("✅ Update Progress");
        updateButton.setFont(new Font("Arial", Font.BOLD, 12));
        updateButton.setBackground(new Color(34, 139, 34));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFocusPainted(false);
        updateButton.addActionListener(this);
        updateButton.setEnabled(false);
        
        cancelButton = new JButton("❌ Cancel");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 12));
        cancelButton.setBackground(new Color(220, 20, 60));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.addActionListener(this);
        
        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);
        
        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame
        add(mainPanel);
    }
    
    private void loadGoals() {
        goalComboBox.removeAllItems();
        ArrayList<Goal> goals = goalService.getAllGoals();
        
        if (goals.isEmpty()) {
            goalComboBox.addItem("No goals available");
            updateButton.setEnabled(false);
        } else {
            goalComboBox.addItem("-- Select a Goal --");
            for (Goal goal : goals) {
                goalComboBox.addItem(goal.getGoalName());
            }
        }
    }
    
    private void updateGoalInfo() {
        String selectedGoalName = (String) goalComboBox.getSelectedItem();
        
        if (selectedGoalName == null || selectedGoalName.equals("-- Select a Goal --") || 
            selectedGoalName.equals("No goals available")) {
            targetLabel.setText("Select a goal first");
            currentProgressLabel.setText("Select a goal first");
            progressBar.setValue(0);
            progressBar.setString("0%");
            updateButton.setEnabled(false);
            return;
        }
        
        Goal goal = goalService.getGoal(selectedGoalName);
        if (goal != null) {
            targetLabel.setText(String.format("%.1f", goal.getTarget()));
            currentProgressLabel.setText(String.format("%.1f", goal.getProgress()));
            
            int progressPercentage = (int) goal.getProgressPercentage();
            progressBar.setValue(progressPercentage);
            progressBar.setString(progressPercentage + "%");
            
            // Change progress bar color based on progress
            if (progressPercentage >= 100) {
                progressBar.setForeground(new Color(0, 128, 0)); // Green
            } else if (progressPercentage >= 70) {
                progressBar.setForeground(new Color(255, 165, 0)); // Orange
            } else {
                progressBar.setForeground(new Color(220, 20, 60)); // Red
            }
            
            updateButton.setEnabled(true);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == goalComboBox) {
            updateGoalInfo();
        } else if (e.getSource() == updateButton) {
            updateProgress();
        } else if (e.getSource() == cancelButton) {
            dispose();
        }
    }
    
    private void updateProgress() {
        try {
            String selectedGoalName = (String) goalComboBox.getSelectedItem();
            String progressText = progressField.getText().trim();
            
            // Validate inputs
            if (selectedGoalName == null || selectedGoalName.equals("-- Select a Goal --")) {
                showError("Please select a goal.");
                return;
            }
            
            if (progressText.isEmpty()) {
                showError("Please enter a progress value.");
                progressField.requestFocus();
                return;
            }
            
            double newProgress;
            try {
                newProgress = Double.parseDouble(progressText);
                if (newProgress < 0) {
                    showError("Progress value cannot be negative.");
                    progressField.requestFocus();
                    return;
                }
            } catch (NumberFormatException ex) {
                showError("Please enter a valid number for progress.");
                progressField.requestFocus();
                return;
            }
            
            // Update progress
            boolean success = goalService.updateProgress(selectedGoalName, newProgress);
            
            if (success) {
                Goal updatedGoal = goalService.getGoal(selectedGoalName);
                String message = String.format("Progress updated successfully! 🎉\n\nGoal: %s\nNew Progress: %.1f\nProgress Percentage: %.1f%%",
                    selectedGoalName, newProgress, updatedGoal.getProgressPercentage());
                
                if (updatedGoal.isCompleted()) {
                    message += "\n\n🏆 Congratulations! Goal completed!";
                }
                
                JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Update parent frame status
                if (parentFrame != null) {
                    parentFrame.updateStatusLabel();
                }
                
                // Refresh goal info
                updateGoalInfo();
                
                // Clear progress field
                progressField.setText("");
                
            } else {
                showError("Failed to update progress. Please try again.");
            }
            
        } catch (Exception ex) {
            showError("An error occurred: " + ex.getMessage());
        }
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }
}
